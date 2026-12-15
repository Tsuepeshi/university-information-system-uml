package university;

import java.time.LocalDate;

/**
 * Простые модульные проверки инвариантов предметной модели без внешних зависимостей.
 * Запуск: java -cp out university.UniversitySelfTest
 */
public class UniversitySelfTest {
    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {
        testEmployeeCountAndDuplicateSsn();
        testResearchEmployeeAttachment();
        testProjectParticipationAndHours();
        testLecturerCourseAndWeeklyLoad();
        testProjectLifecycle();
        testDeanAssignmentRequiresEmployee();

        System.out.println("Пройдено проверок: " + passed + ", ошибок: " + failed);
        if (failed > 0) {
            System.exit(1);
        }
    }

    private static void check(boolean condition, String message) {
        if (condition) {
            passed++;
        } else {
            failed++;
            System.out.println("FAIL: " + message);
        }
    }

    private static void expectThrows(Runnable action, Class<? extends RuntimeException> type, String message) {
        try {
            action.run();
            failed++;
            System.out.println("FAIL: ожидалось исключение " + type.getSimpleName() + " — " + message);
        } catch (RuntimeException ex) {
            check(type.isInstance(ex), message + " (получено " + ex.getClass().getSimpleName() + ")");
        }
    }

    private static University sampleUniversity() {
        University university = new University("ВГУ");
        university.hireEmployee(new AdministrativeEmployee("SSN-1", "Иванова М.П.", "ivanova@vsu.ru"));
        return university;
    }

    private static void testEmployeeCountAndDuplicateSsn() {
        University university = sampleUniversity();
        check(university.getEmployeeCount() == 1, "число сотрудников = 1");
        expectThrows(() -> university.hireEmployee(
                        new AdministrativeEmployee("SSN-1", "Дубликат", "dup@vsu.ru")),
                IllegalArgumentException.class, "повторный социальный код запрещён");
    }

    private static void testResearchEmployeeAttachment() {
        University university = sampleUniversity();
        Faculty faculty = university.addFaculty("ФКН");
        Institute institute = faculty.addInstitute("ПиИТ", "ауд. 220");
        ResearchEmployee researcher = new ResearchEmployee("SSN-2", "Петров И.С.", "petrov@vsu.ru", "Системная динамика");
        university.hireEmployee(researcher);
        researcher.attachToInstitute(institute);

        check(researcher.getInstitutes().contains(institute), "сотрудник прикреплён к кафедре");
        check(institute.getResearchEmployees().contains(researcher), "обратная ссылка на кафедре заполнена");
        check(university.getResearchEmployeesByInstitute(institute).contains(researcher),
                "выборка сотрудников кафедры работает");
    }

    private static void testProjectParticipationAndHours() {
        University university = sampleUniversity();
        ResearchEmployee researcher = new ResearchEmployee("SSN-3", "Кузнецов О.В.", "kuznetsov@vsu.ru", "Базы данных");
        university.hireEmployee(researcher);
        Project project = university.createProject("Учебные траектории",
                LocalDate.of(2026, 2, 1), LocalDate.of(2026, 12, 31));

        ProjectAssignment assignment = university.assignResearchToProject(researcher, project, 120);

        check(assignment.getHours() == 120, "часы участия сохраняются в ассоциативном классе");
        check(project.getTotalHours() == 120, "суммарные часы проекта рассчитаны");
        check(researcher.getTotalProjectHours() == 120, "суммарные часы сотрудника рассчитаны");
        check(project.getAssignments().contains(assignment), "назначение добавлено в проект");
        expectThrows(() -> researcher.assignToProject(project, 0),
                IllegalArgumentException.class, "неположительные часы запрещены");
    }

    private static void testLecturerCourseAndWeeklyLoad() {
        University university = sampleUniversity();
        Lecturer lecturer = new Lecturer("SSN-4", "Смирнова А.Д.", "smirnova@vsu.ru", "Программная инженерия");
        university.hireEmployee(lecturer);
        Course course = university.createCourse("CS-101", "Программирование", 6);
        university.assignLecturerToCourse(lecturer, course);

        check(lecturer.getCourses().contains(course), "курс назначен преподавателю");
        check(course.getLecturers().contains(lecturer), "обратная ссылка на курсе заполнена");
        check(lecturer.getWeeklyLoad() == 6, "недельная нагрузка рассчитана");
        expectThrows(() -> university.createCourse("CS-101", "Дубликат", 4),
                IllegalArgumentException.class, "уникальность номера курса проверяется");
    }

    private static void testProjectLifecycle() {
        Project project = new Project("Проект", LocalDate.of(2026, 1, 1), LocalDate.of(2026, 12, 31));
        check(project.getStatus() == ProjectStatus.PLANNED, "новый проект в состоянии PLANNED");
        project.start();
        check(project.getStatus() == ProjectStatus.ACTIVE, "после start() проект ACTIVE");
        project.complete();
        check(project.getStatus() == ProjectStatus.COMPLETED, "после complete() проект COMPLETED");
        expectThrows(project::start, IllegalStateException.class, "повторный запуск завершённого проекта запрещён");
    }

    private static void testDeanAssignmentRequiresEmployee() {
        University university = sampleUniversity();
        Faculty faculty = university.addFaculty("ФКН");
        Employee dean = university.getEmployeeBySsn("SSN-1");
        university.assignDean(faculty, dean);
        check(faculty.getDean() == dean, "декан назначен");
        expectThrows(() -> university.assignDean(faculty,
                        new AdministrativeEmployee("SSN-X", "Не работает", "x@vsu.ru")),
                IllegalArgumentException.class, "деканом может быть только сотрудник университета");
    }
}

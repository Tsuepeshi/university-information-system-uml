package university;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

/**
 * Консольное приложение «Университетская информационная система».
 * Запуск без аргументов — интерактивное меню; запуск с --demo — демонстрационный сценарий.
 */
public class Main {

    public static void main(String[] args) {
        if (args.length > 0 && args[0].equals("--demo")) {
            runDemo();
        } else {
            runInteractive(new Scanner(System.in));
        }
    }

    private static void runDemo() {
        System.out.println("======================================================================");
        System.out.println("  Университетская информационная система — демонстрация работы");
        System.out.println("======================================================================");

        University university = new University("Воронежский государственный университет");

        Faculty fkn = university.addFaculty("Факультет компьютерных наук");
        Faculty fpm = university.addFaculty("Факультет прикладной математики, информатики и механики");
        Institute piit = fkn.addInstitute("Кафедра программирования и информационных технологий",
                "г. Воронеж, Университетская пл., 1, ауд. 220");
        Institute mm = fpm.addInstitute("Кафедра математического моделирования",
                "г. Воронеж, Университетская пл., 1, ауд. 315");

        Lecturer dean = new Lecturer("SSN-001", "Смирнова Анна Дмитриевна", "smirnova@vsu.ru",
                "Программная инженерия");
        ResearchEmployee researcher = new ResearchEmployee("SSN-002", "Петров Иван Сергеевич",
                "petrov@vsu.ru", "Системная динамика");
        ResearchEmployee researcher2 = new ResearchEmployee("SSN-003", "Кузнецов Олег Викторович",
                "kuznetsov@vsu.ru", "Базы данных");
        AdministrativeEmployee administrator = new AdministrativeEmployee("SSN-004",
                "Иванова Мария Петровна", "ivanova@vsu.ru");

        university.hireEmployee(dean);
        university.hireEmployee(researcher);
        university.hireEmployee(researcher2);
        university.hireEmployee(administrator);

        university.assignDean(fkn, dean);
        dean.attachToInstitute(piit);
        researcher.attachToInstitute(piit);
        researcher2.attachToInstitute(mm);

        Project project = university.createProject("Интеллектуальный анализ учебных траекторий",
                LocalDate.of(2026, 2, 1), LocalDate.of(2026, 12, 31));
        project.start();
        ProjectAssignment a1 = university.assignResearchToProject(researcher, project, 120);
        ProjectAssignment a2 = university.assignResearchToProject(dean, project, 60);

        Course course = university.createCourse("CS-101", "Программирование", 6);
        university.assignLecturerToCourse(dean, course);

        System.out.println("\n=== 1. Структура университета ===");
        System.out.println("Университет: " + university.getName());
        for (Faculty faculty : university.getFaculties()) {
            System.out.println("  " + faculty);
            for (Institute institute : faculty.getInstitutes()) {
                System.out.println("      " + institute);
                for (ResearchEmployee employee : university.getResearchEmployeesByInstitute(institute)) {
                    System.out.println("          прикреплён: " + employee.getName()
                            + " (область: " + employee.getResearchArea() + ")");
                }
            }
        }

        System.out.println("\n=== 2. Сотрудники ===");
        System.out.println("Общее число сотрудников: " + university.getEmployeeCount());
        for (Employee employee : university.getEmployees()) {
            System.out.println("  " + employee);
        }
        System.out.println("Декан факультета «" + fkn.getName() + "»: " + fkn.getDean().getName());

        System.out.println("\n=== 3. Проект и назначения ===");
        System.out.println(project);
        System.out.println("Назначение: " + a1);
        System.out.println("Назначение: " + a2);
        System.out.println("Часы Петрова И.С. в проектах: " + researcher.getTotalProjectHours());
        System.out.println("Суммарные часы проекта: " + project.getTotalHours());

        System.out.println("\n=== 4. Учебные курсы ===");
        System.out.println(course);
        for (Lecturer lecturer : course.getLecturers()) {
            System.out.println("  ведёт преподаватель: " + lecturer.getName()
                    + " (" + lecturer.getRole() + ")");
        }
        System.out.println("Курсов у преподавателя " + dean.getName() + ": " + dean.getCourses().size());
        System.out.println("Недельная нагрузка преподавателя " + dean.getName() + ": "
                + dean.getWeeklyLoad() + " ч./нед.");

        project.complete();
        System.out.println("\n=== 5. Завершение проекта ===");
        System.out.println("Статус проекта после complete(): " + project.getStatus());
        System.out.println("\nДемонстрация завершена успешно.");
    }

    private static void runInteractive(Scanner scanner) {
        University university = new University("Воронежский государственный университет");
        System.out.println("Университетская информационная система (консольный режим)");
        while (true) {
            printMenu();
            System.out.print("Выберите действие: ");
            String choice = scanner.hasNextLine() ? scanner.nextLine().trim() : "0";
            try {
                switch (choice) {
                    case "1" -> addFaculty(university, scanner);
                    case "2" -> addInstitute(university, scanner);
                    case "3" -> hireEmployee(university, scanner);
                    case "4" -> assignDean(university, scanner);
                    case "5" -> attachResearcher(university, scanner);
                    case "6" -> createProject(university, scanner);
                    case "7" -> startProject(university, scanner);
                    case "8" -> assignResearcherToProject(university, scanner);
                    case "9" -> createCourse(university, scanner);
                    case "10" -> assignLecturerToCourse(university, scanner);
                    case "11" -> printState(university);
                    case "0" -> {
                        System.out.println("Выход.");
                        return;
                    }
                    default -> System.out.println("Неизвестная команда.");
                }
            } catch (RuntimeException ex) {
                System.out.println("Ошибка: " + ex.getMessage());
            }
        }
    }

    private static void printMenu() {
        System.out.println("""
                --------------------------------------------
                1. Добавить факультет
                2. Добавить кафедру
                3. Принять сотрудника
                4. Назначить декана
                5. Прикрепить научного сотрудника к кафедре
                6. Создать проект
                7. Запустить проект
                8. Назначить сотрудника на проект
                9. Создать курс
                10. Назначить преподавателя на курс
                11. Показать состояние системы
                0. Выход
                --------------------------------------------""");
    }

    private static String ask(Scanner scanner, String prompt) {
        System.out.print(prompt);
        return scanner.hasNextLine() ? scanner.nextLine().trim() : "";
    }

    private static void addFaculty(University university, Scanner scanner) {
        Faculty faculty = university.addFaculty(ask(scanner, "Название факультета: "));
        System.out.println("Создан: " + faculty);
    }

    private static void addInstitute(University university, Scanner scanner) {
        Faculty faculty = university.findFacultyByName(ask(scanner, "Название факультета: "));
        if (faculty == null) {
            System.out.println("Факультет не найден.");
            return;
        }
        Institute institute = faculty.addInstitute(ask(scanner, "Название кафедры: "),
                ask(scanner, "Адрес кафедры: "));
        System.out.println("Создана: " + institute);
    }

    private static void hireEmployee(University university, Scanner scanner) {
        String type = ask(scanner, "Тип (1 — научный, 2 — преподаватель, 3 — административный): ");
        String ssn = ask(scanner, "Социальный код: ");
        String name = ask(scanner, "ФИО: ");
        String email = ask(scanner, "E-mail: ");
        Employee employee;
        if (type.equals("1")) {
            employee = new ResearchEmployee(ssn, name, email, ask(scanner, "Область исследований: "));
        } else if (type.equals("2")) {
            employee = new Lecturer(ssn, name, email, ask(scanner, "Область исследований: "));
        } else if (type.equals("3")) {
            employee = new AdministrativeEmployee(ssn, name, email);
        } else {
            System.out.println("Неизвестный тип сотрудника.");
            return;
        }
        university.hireEmployee(employee);
        System.out.println("Принят: " + employee);
    }

    private static void assignDean(University university, Scanner scanner) {
        Faculty faculty = university.findFacultyByName(ask(scanner, "Название факультета: "));
        Employee employee = university.getEmployeeBySsn(ask(scanner, "Социальный код сотрудника: "));
        university.assignDean(faculty, employee);
        System.out.println("Декан назначен: " + faculty);
    }

    private static void attachResearcher(University university, Scanner scanner) {
        Employee employee = university.getEmployeeBySsn(ask(scanner, "Социальный код сотрудника: "));
        if (!(employee instanceof ResearchEmployee researcher)) {
            System.out.println("Сотрудник не является научным сотрудником.");
            return;
        }
        Faculty faculty = university.findFacultyByName(ask(scanner, "Название факультета: "));
        if (faculty == null) {
            System.out.println("Факультет не найден.");
            return;
        }
        Institute institute = faculty.findInstituteByName(ask(scanner, "Название кафедры: "));
        if (institute == null) {
            System.out.println("Кафедра не найдена.");
            return;
        }
        researcher.attachToInstitute(institute);
        System.out.println(researcher.getName() + " прикреплён к кафедре «" + institute.getName() + "».");
    }

    private static void createProject(University university, Scanner scanner) {
        Project project = university.createProject(
                ask(scanner, "Название проекта: "),
                LocalDate.parse(ask(scanner, "Дата начала (ГГГГ-ММ-ДД): ")),
                LocalDate.parse(ask(scanner, "Дата окончания (ГГГГ-ММ-ДД): ")));
        System.out.println("Создан: " + project);
    }

    private static void startProject(University university, Scanner scanner) {
        Project project = university.findProjectByName(ask(scanner, "Название проекта: "));
        if (project == null) {
            System.out.println("Проект не найден.");
            return;
        }
        project.start();
        System.out.println("Проект запущен: " + project);
    }

    private static void assignResearcherToProject(University university, Scanner scanner) {
        Employee employee = university.getEmployeeBySsn(ask(scanner, "Социальный код сотрудника: "));
        if (!(employee instanceof ResearchEmployee researcher)) {
            System.out.println("Сотрудник не является научным сотрудником.");
            return;
        }
        Project project = university.findProjectByName(ask(scanner, "Название проекта: "));
        int hours = Integer.parseInt(ask(scanner, "Количество часов: "));
        ProjectAssignment assignment = university.assignResearchToProject(researcher, project, hours);
        System.out.println("Назначено: " + assignment);
    }

    private static void createCourse(University university, Scanner scanner) {
        Course course = university.createCourse(
                ask(scanner, "Номер курса: "),
                ask(scanner, "Название курса: "),
                Integer.parseInt(ask(scanner, "Часов в неделю: ")));
        System.out.println("Создан: " + course);
    }

    private static void assignLecturerToCourse(University university, Scanner scanner) {
        Lecturer lecturer = university.getLecturerBySsn(ask(scanner, "Социальный код преподавателя: "));
        if (lecturer == null) {
            System.out.println("Преподаватель не найден.");
            return;
        }
        Course course = university.findCourseById(ask(scanner, "Номер курса: "));
        university.assignLecturerToCourse(lecturer, course);
        System.out.println("Преподаватель " + lecturer.getName() + " назначен на курс " + course);
    }

    private static void printState(University university) {
        System.out.println("Университет: " + university.getName());
        System.out.println("Сотрудников: " + university.getEmployeeCount());
        for (Faculty faculty : university.getFaculties()) {
            System.out.println("  " + faculty);
            for (Institute institute : faculty.getInstitutes()) {
                System.out.println("      " + institute);
            }
        }
        for (Project project : university.getProjects()) {
            System.out.println("  " + project);
            for (ProjectAssignment assignment : project.getAssignments()) {
                System.out.println("      " + assignment);
            }
        }
        for (Course course : university.getCourses()) {
            System.out.println("  " + course + ", преподавателей: " + course.getLecturers().size());
        }
        List<Employee> employees = university.getEmployees();
        for (Employee employee : employees) {
            System.out.println("  " + employee);
        }
    }
}

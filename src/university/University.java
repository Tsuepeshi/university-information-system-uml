package university;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Университетская информационная система: корневой класс предметной области.
 */
public class University {
    private final String name;
    private final List<Faculty> faculties = new ArrayList<>();
    private final List<Employee> employees = new ArrayList<>();
    private final List<Project> projects = new ArrayList<>();
    private final List<Course> courses = new ArrayList<>();

    public University(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Название университета не может быть пустым");
        }
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public Faculty addFaculty(String name) {
        Faculty faculty = new Faculty(name);
        faculties.add(faculty);
        return faculty;
    }

    public List<Faculty> getFaculties() {
        return Collections.unmodifiableList(faculties);
    }

    public Faculty findFacultyByName(String name) {
        for (Faculty faculty : faculties) {
            if (faculty.getName().equalsIgnoreCase(name)) {
                return faculty;
            }
        }
        return null;
    }

    public void hireEmployee(Employee employee) {
        if (employee == null) {
            throw new IllegalArgumentException("Сотрудник не задан");
        }
        if (getEmployeeBySsn(employee.getSocialSecurityNumber()) != null) {
            throw new IllegalArgumentException("Сотрудник с таким социальным кодом уже работает");
        }
        employees.add(employee);
    }

    public List<Employee> getEmployees() {
        return Collections.unmodifiableList(employees);
    }

    public Employee getEmployeeBySsn(String socialSecurityNumber) {
        for (Employee employee : employees) {
            if (employee.getSocialSecurityNumber().equals(socialSecurityNumber)) {
                return employee;
            }
        }
        return null;
    }

    public Employee getEmployeeByName(String name) {
        for (Employee employee : employees) {
            if (employee.getName().equalsIgnoreCase(name)) {
                return employee;
            }
        }
        return null;
    }

    public Lecturer getLecturerBySsn(String socialSecurityNumber) {
        Employee employee = getEmployeeBySsn(socialSecurityNumber);
        if (employee instanceof Lecturer lecturer) {
            return lecturer;
        }
        return null;
    }

    public int getEmployeeCount() {
        return employees.size();
    }

    public void assignDean(Faculty faculty, Employee employee) {
        if (faculty == null || !faculties.contains(faculty)) {
            throw new IllegalArgumentException("Факультет не найден");
        }
        if (employee == null || !employees.contains(employee)) {
            throw new IllegalArgumentException("Сотрудник не работает в университете");
        }
        faculty.setDean(employee);
    }

    public Project createProject(String name, LocalDate startDate, LocalDate endDate) {
        Project project = new Project(name, startDate, endDate);
        projects.add(project);
        return project;
    }

    public List<Project> getProjects() {
        return Collections.unmodifiableList(projects);
    }

    public Project findProjectByName(String name) {
        for (Project project : projects) {
            if (project.getName().equalsIgnoreCase(name)) {
                return project;
            }
        }
        return null;
    }

    public ProjectAssignment assignResearchToProject(ResearchEmployee employee, Project project, int hours) {
        if (employee == null || !employees.contains(employee)) {
            throw new IllegalArgumentException("Научный сотрудник не работает в университете");
        }
        if (project == null || !projects.contains(project)) {
            throw new IllegalArgumentException("Проект не зарегистрирован в университете");
        }
        return employee.assignToProject(project, hours);
    }

    public Course createCourse(String courseId, String name, int weeklyDuration) {
        if (findCourseById(courseId) != null) {
            throw new IllegalArgumentException("Курс с таким номером уже существует");
        }
        Course course = new Course(courseId, name, weeklyDuration);
        courses.add(course);
        return course;
    }

    public List<Course> getCourses() {
        return Collections.unmodifiableList(courses);
    }

    public Course findCourseById(String courseId) {
        for (Course course : courses) {
            if (course.getCourseId().equalsIgnoreCase(courseId)) {
                return course;
            }
        }
        return null;
    }

    public void assignLecturerToCourse(Lecturer lecturer, Course course) {
        if (lecturer == null || !employees.contains(lecturer)) {
            throw new IllegalArgumentException("Преподаватель не работает в университете");
        }
        if (course == null || !courses.contains(course)) {
            throw new IllegalArgumentException("Курс не зарегистрирован в университете");
        }
        lecturer.assignCourse(course);
    }

    public List<ResearchEmployee> getResearchEmployeesByInstitute(Institute institute) {
        List<ResearchEmployee> result = new ArrayList<>();
        for (Employee employee : employees) {
            if (employee instanceof ResearchEmployee researchEmployee
                    && researchEmployee.getInstitutes().contains(institute)) {
                result.add(researchEmployee);
            }
        }
        return result;
    }
}

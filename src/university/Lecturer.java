package university;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Преподаватель — научный сотрудник, который ведёт учебные курсы.
 */
public class Lecturer extends ResearchEmployee {
    private final List<Course> courses = new ArrayList<>();

    public Lecturer(String socialSecurityNumber, String name, String email, String researchArea) {
        super(socialSecurityNumber, name, email, researchArea);
    }

    public void assignCourse(Course course) {
        if (course == null) {
            throw new IllegalArgumentException("Курс не задан");
        }
        if (!courses.contains(course)) {
            courses.add(course);
            course.addLecturer(this);
        }
    }

    public List<Course> getCourses() {
        return Collections.unmodifiableList(courses);
    }

    public int getWeeklyLoad() {
        int total = 0;
        for (Course course : courses) {
            total += course.getWeeklyDuration();
        }
        return total;
    }

    @Override
    public String getRole() {
        return "Преподаватель";
    }
}

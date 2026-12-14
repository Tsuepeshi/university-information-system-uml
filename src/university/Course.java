package university;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Учебный курс.
 */
public class Course {
    private final String courseId;
    private final String name;
    private final int weeklyDuration;
    private final List<Lecturer> lecturers = new ArrayList<>();

    public Course(String courseId, String name, int weeklyDuration) {
        if (courseId == null || courseId.isBlank()) {
            throw new IllegalArgumentException("Номер курса не может быть пустым");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Название курса не может быть пустым");
        }
        if (weeklyDuration <= 0) {
            throw new IllegalArgumentException("Количество часов в неделю должно быть положительным");
        }
        this.courseId = courseId;
        this.name = name;
        this.weeklyDuration = weeklyDuration;
    }

    public String getCourseId() {
        return courseId;
    }

    public String getName() {
        return name;
    }

    public int getWeeklyDuration() {
        return weeklyDuration;
    }

    public void addLecturer(Lecturer lecturer) {
        if (lecturer == null) {
            throw new IllegalArgumentException("Преподаватель не задан");
        }
        if (!lecturers.contains(lecturer)) {
            lecturers.add(lecturer);
        }
    }

    public List<Lecturer> getLecturers() {
        return Collections.unmodifiableList(lecturers);
    }

    @Override
    public String toString() {
        return String.format("Курс %s «%s», %d ч./нед.", courseId, name, weeklyDuration);
    }
}

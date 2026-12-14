package university;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Научный проект университета.
 */
public class Project {
    private final String name;
    private final LocalDate startDate;
    private final LocalDate endDate;
    private ProjectStatus status;
    private final List<ProjectAssignment> assignments = new ArrayList<>();

    public Project(String name, LocalDate startDate, LocalDate endDate) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Название проекта не может быть пустым");
        }
        if (startDate == null || endDate == null) {
            throw new IllegalArgumentException("Даты проекта должны быть заданы");
        }
        if (endDate.isBefore(startDate)) {
            throw new IllegalArgumentException("Дата окончания не может быть раньше даты начала");
        }
        this.name = name;
        this.startDate = startDate;
        this.endDate = endDate;
        this.status = ProjectStatus.PLANNED;
    }

    public String getName() {
        return name;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public ProjectStatus getStatus() {
        return status;
    }

    public void start() {
        if (status != ProjectStatus.PLANNED) {
            throw new IllegalStateException("Запустить можно только запланированный проект");
        }
        status = ProjectStatus.ACTIVE;
    }

    public void complete() {
        if (status != ProjectStatus.ACTIVE) {
            throw new IllegalStateException("Завершить можно только активный проект");
        }
        status = ProjectStatus.COMPLETED;
    }

    public void addAssignment(ProjectAssignment assignment) {
        if (assignment == null) {
            throw new IllegalArgumentException("Назначение не задано");
        }
        if (!assignments.contains(assignment)) {
            assignments.add(assignment);
        }
    }

    public List<ProjectAssignment> getAssignments() {
        return Collections.unmodifiableList(assignments);
    }

    public int getTotalHours() {
        int total = 0;
        for (ProjectAssignment assignment : assignments) {
            total += assignment.getHours();
        }
        return total;
    }

    @Override
    public String toString() {
        return String.format("Проект «%s» (%s — %s), статус: %s, всего часов: %d",
                name, startDate, endDate, status, getTotalHours());
    }
}

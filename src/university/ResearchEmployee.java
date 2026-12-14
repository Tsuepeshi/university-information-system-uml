package university;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Научный сотрудник университета.
 * Прикреплён к одной или нескольким кафедрам, участвует в проектах.
 */
public class ResearchEmployee extends Employee {
    private String researchArea;
    private final List<Institute> institutes = new ArrayList<>();
    private final List<ProjectAssignment> assignments = new ArrayList<>();

    public ResearchEmployee(String socialSecurityNumber, String name, String email, String researchArea) {
        super(socialSecurityNumber, name, email);
        if (researchArea == null || researchArea.isBlank()) {
            throw new IllegalArgumentException("Область исследований не может быть пустой");
        }
        this.researchArea = researchArea;
    }

    public String getResearchArea() {
        return researchArea;
    }

    public void setResearchArea(String researchArea) {
        if (researchArea == null || researchArea.isBlank()) {
            throw new IllegalArgumentException("Область исследований не может быть пустой");
        }
        this.researchArea = researchArea;
    }

    public void attachToInstitute(Institute institute) {
        if (institute == null) {
            throw new IllegalArgumentException("Кафедра не задана");
        }
        if (!institutes.contains(institute)) {
            institutes.add(institute);
            institute.addResearchEmployee(this);
        }
    }

    public List<Institute> getInstitutes() {
        return Collections.unmodifiableList(institutes);
    }

    public ProjectAssignment assignToProject(Project project, int hours) {
        if (project == null) {
            throw new IllegalArgumentException("Проект не задан");
        }
        if (hours <= 0) {
            throw new IllegalArgumentException("Количество часов должно быть положительным");
        }
        ProjectAssignment assignment = new ProjectAssignment(this, project, hours);
        assignments.add(assignment);
        project.addAssignment(assignment);
        return assignment;
    }

    public List<ProjectAssignment> getAssignments() {
        return Collections.unmodifiableList(assignments);
    }

    public int getTotalProjectHours() {
        int total = 0;
        for (ProjectAssignment assignment : assignments) {
            total += assignment.getHours();
        }
        return total;
    }

    @Override
    public String getRole() {
        return "Научный сотрудник";
    }
}

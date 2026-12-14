package university;

/**
 * Ассоциативный класс: участие научного сотрудника в проекте с указанием часов.
 */
public class ProjectAssignment {
    private final ResearchEmployee researchEmployee;
    private final Project project;
    private int hours;

    public ProjectAssignment(ResearchEmployee researchEmployee, Project project, int hours) {
        if (researchEmployee == null || project == null) {
            throw new IllegalArgumentException("Сотрудник и проект должны быть заданы");
        }
        if (hours <= 0) {
            throw new IllegalArgumentException("Количество часов должно быть положительным");
        }
        this.researchEmployee = researchEmployee;
        this.project = project;
        this.hours = hours;
    }

    public ResearchEmployee getResearchEmployee() {
        return researchEmployee;
    }

    public Project getProject() {
        return project;
    }

    public int getHours() {
        return hours;
    }

    public void setHours(int hours) {
        if (hours <= 0) {
            throw new IllegalArgumentException("Количество часов должно быть положительным");
        }
        this.hours = hours;
    }

    @Override
    public String toString() {
        return String.format("%s участвует в проекте «%s» — %d ч.",
                researchEmployee.getName(), project.getName(), hours);
    }
}

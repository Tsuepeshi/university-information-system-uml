package university;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Кафедра (institute) в составе факультета.
 */
public class Institute {
    private final String name;
    private final String address;
    private final Faculty faculty;
    private final List<ResearchEmployee> researchEmployees = new ArrayList<>();

    public Institute(String name, String address, Faculty faculty) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Название кафедры не может быть пустым");
        }
        if (address == null || address.isBlank()) {
            throw new IllegalArgumentException("Адрес кафедры не может быть пустым");
        }
        if (faculty == null) {
            throw new IllegalArgumentException("Кафедра должна входить в факультет");
        }
        this.name = name;
        this.address = address;
        this.faculty = faculty;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public Faculty getFaculty() {
        return faculty;
    }

    public void addResearchEmployee(ResearchEmployee employee) {
        if (employee == null) {
            throw new IllegalArgumentException("Сотрудник не задан");
        }
        if (!researchEmployees.contains(employee)) {
            researchEmployees.add(employee);
        }
    }

    public List<ResearchEmployee> getResearchEmployees() {
        return Collections.unmodifiableList(researchEmployees);
    }

    @Override
    public String toString() {
        return String.format("Кафедра «%s», адрес: %s", name, address);
    }
}

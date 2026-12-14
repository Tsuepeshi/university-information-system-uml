package university;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Факультет университета.
 */
public class Faculty {
    private final String name;
    private Employee dean;
    private final List<Institute> institutes = new ArrayList<>();

    public Faculty(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Название факультета не может быть пустым");
        }
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setDean(Employee employee) {
        if (employee == null) {
            throw new IllegalArgumentException("Деканом может быть только сотрудник университета");
        }
        this.dean = employee;
    }

    public Employee getDean() {
        return dean;
    }

    public Institute addInstitute(String name, String address) {
        Institute institute = new Institute(name, address, this);
        institutes.add(institute);
        return institute;
    }

    public List<Institute> getInstitutes() {
        return Collections.unmodifiableList(institutes);
    }

    public Institute findInstituteByName(String name) {
        for (Institute institute : institutes) {
            if (institute.getName().equalsIgnoreCase(name)) {
                return institute;
            }
        }
        return null;
    }

    @Override
    public String toString() {
        String deanName = dean == null ? "не назначен" : dean.getName();
        return String.format("Факультет «%s», декан: %s, кафедр: %d", name, deanName, institutes.size());
    }
}

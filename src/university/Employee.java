package university;

/**
 * Абстрактный сотрудник университета.
 * Содержит общие атрибуты: социальный код, имя, электронный адрес.
 */
public abstract class Employee {
    private final String socialSecurityNumber;
    private final String name;
    private String email;

    protected Employee(String socialSecurityNumber, String name, String email) {
        if (socialSecurityNumber == null || socialSecurityNumber.isBlank()) {
            throw new IllegalArgumentException("Социальный код не может быть пустым");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Имя сотрудника не может быть пустым");
        }
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("E-mail сотрудника не может быть пустым");
        }
        this.socialSecurityNumber = socialSecurityNumber;
        this.name = name;
        this.email = email;
    }

    public String getSocialSecurityNumber() {
        return socialSecurityNumber;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("E-mail сотрудника не может быть пустым");
        }
        this.email = email;
    }

    public abstract String getRole();

    @Override
    public String toString() {
        return String.format("%s [%s]: %s, %s", getRole(), socialSecurityNumber, name, email);
    }
}

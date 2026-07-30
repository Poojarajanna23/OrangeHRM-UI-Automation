package model;

public class EmployeeData {

    private final String firstName;
    private final String middleName;
    private final String lastName;

    public EmployeeData(
            String firstName,
            String middleName,
            String lastName) {

        this.firstName = firstName;
        this.middleName = middleName;
        this.lastName = lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getMiddleName() {
        return middleName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getFullName() {

        return firstName
                + " "
                + middleName
                + " "
                + lastName;
    }
}
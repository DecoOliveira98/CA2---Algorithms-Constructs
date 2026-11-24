package model;

/**
 * Represents an employee with a name, manager type, and department.
 */
public class Employee {

    // Fields
    private String name;
    private String managerType;
    private String department;

    // Constructor
    public Employee(String name, String managerType, String department) {
        this.name = name;
        this.managerType = managerType;
        this.department = department;
    }
    // Getters

    public String getName() {
        return name;
    }

    public String getManagerType() {
        return managerType;
    }

    public String getDepartment() {
        return department;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setManagerType(String managerType) {
        this.managerType = managerType;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    // Override the toString method to provide a string representation of the
    // employee
    @Override
    public String toString() {
        return name + " | " + managerType + " | " + department;
    }
}
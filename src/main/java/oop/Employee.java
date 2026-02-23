package oop;

public class Employee extends Person {
    private String surname;
    private String employeeId;
    private double salary;

    public Employee(String name, String surname) {
        super(name);
        this.surname = surname;
    }

    public Employee(String name, String surname, int age) {
        super(name);
        this.surname = surname;
        setAge(age);
    }

    public Employee(String name, String surname, int age, String employeeId) {
        this(name, surname, age);
        this.employeeId = employeeId;
    }

    // Getters and setters
    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    @Override
    void print() {
        System.out.println("Name: " + getName() + " Surname: " + surname +
                " age: " + getAge() +
                (employeeId != null ? " ID: " + employeeId : ""));
    }

    @Override
    public String toString() {
        return String.format("Employee[name=%s, surname=%s, age=%d%s]",
                getName(), surname, getAge(),
                employeeId != null ? ", id=" + employeeId : "");
    }
}
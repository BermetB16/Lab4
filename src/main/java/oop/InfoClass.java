package oop;

import java.util.ArrayList;
import java.util.List;

public class InfoClass {
    public static void main(String[] args) {
        ArrayList<Person> people = new ArrayList<>();

        // Creating persons
        Person person1 = new Person("Bem");
        person1.setAge(19);
        people.add(person1);

        Person person2 = new Person("Beka");
        person2.setAge(20);
        people.add(person2);

        // Creating employees
        Employee employee1 = new Employee("Guli", "Goldosheva", 35, "EMP001");
        employee1.setSalary(50000.0);
        people.add(employee1);

        Employee employee2 = new Employee("Larisa", "Nikolaevna", 45, "EMP002");
        employee2.setSalary(75000.0);
        people.add(employee2);

        // Polymorphic method calls
        System.out.println("=== All People ===");
        for (Person person : people) {
            person.print();
        }

        // Demonstrate toString()
        System.out.println("\n=== Using toString() ===");
        for (Person person : people) {
            System.out.println(person);
        }

        // Filter employees only
        System.out.println("\n=== Only Employees ===");
        people.stream()
                .filter(p -> p instanceof Employee)
                .map(p -> (Employee) p)
                .forEach(e -> System.out.println(e.getName() + " " +
                        e.getSurname() +
                        " earns: $" + e.getSalary()));
    }
}
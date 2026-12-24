package com.kuldeep.dsa.common;

import java.util.Objects;

/**
 * Simple immutable value object used for custom-object questions
 * (sorting by a field, grouping, equals/hashCode for HashSet/HashMap keys).
 */
public final class Employee {
    private final int id;
    private final String name;
    private final String department;
    private final double salary;

    public Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public double getSalary() {
        return salary;
    }

    /** Two employees are equal when every field matches. */
    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Employee)) {
            return false;
        }
        Employee that = (Employee) other;
        return id == that.id
                && Double.compare(salary, that.salary) == 0
                && Objects.equals(name, that.name)
                && Objects.equals(department, that.department);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, department, salary);
    }

    @Override
    public String toString() {
        return "Employee{id=" + id + ", name='" + name + "', department='" + department
                + "', salary=" + salary + "}";
    }
}

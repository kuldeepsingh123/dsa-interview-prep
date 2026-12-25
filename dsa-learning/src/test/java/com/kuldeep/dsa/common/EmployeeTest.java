package com.kuldeep.dsa.common;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Employee (support code, already implemented)")
class EmployeeTest {

    @Test
    @DisplayName("equal fields -> equal objects and hash codes; a HashSet keeps one copy")
    void equalsAndHashCodeUseAllFields() {
        Employee a = new Employee(1, "Asha", "Eng", 100_000);
        Employee b = new Employee(1, "Asha", "Eng", 100_000);
        Employee c = new Employee(2, "Ravi", "Eng", 90_000);
        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
        assertNotEquals(a, c);

        Set<Employee> set = new HashSet<>(List.of(a, b, c));
        assertEquals(2, set.size());
    }

    @Test
    @DisplayName("can be sorted by salary with a Comparator")
    void sortsBySalaryWithComparator() {
        List<Employee> employees = new ArrayList<>(List.of(
                new Employee(1, "Asha", "Eng", 100_000),
                new Employee(2, "Ravi", "Ops", 70_000),
                new Employee(3, "Meera", "Eng", 85_000)));
        employees.sort(Comparator.comparingDouble(Employee::getSalary));
        assertEquals("Ravi", employees.get(0).getName());
        assertEquals("Asha", employees.get(2).getName());
        assertTrue(employees.get(1).toString().contains("Meera"));
    }
}

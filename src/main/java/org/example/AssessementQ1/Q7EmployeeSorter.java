package org.example.AssessementQ1;


    import java.util.*;

    // Employee class
    class Employee {
        private int id;
        private String name;
        private double salary;

        // Constructor
        public Employee(int id, String name, double salary) {
            this.id = id;
            this.name = name;
            this.salary = salary;
        }

        // Getters
        public int getId() {
            return id;
        }

        public String getName() {
            return name;
        }

        public double getSalary() {
            return salary;
        }

        // toString for printing
        @Override
        public String toString() {
            return "Employee{" + "id=" + id + ", name='" + name + '\'' + ", salary=" + salary + '}';
        }
    }

    // Comparator to sort by salary
    class SalaryComparator implements Comparator<Employee> {
        @Override
        public int compare(Employee e1, Employee e2) {
            return Double.compare(e1.getSalary(), e2.getSalary());
        }
    }

    // Main class to test sorting
    public class Q7EmployeeSorter {
        public static void main(String[] args) {
            List<Employee> employees = new ArrayList<>();

            // Adding employees
            employees.add(new Employee(101, "Alice", 75000));
            employees.add(new Employee(102, "Bob", 60000));
            employees.add(new Employee(103, "Charlie", 85000));
            employees.add(new Employee(104, "David", 50000));

            System.out.println("Before sorting by salary:");
            for (Employee emp : employees) {
                System.out.println(emp);
            }

            // Sorting using Comparator
            employees.sort(new SalaryComparator());

            System.out.println("\nAfter sorting by salary (ascending):");
            for (Employee emp : employees) {
                System.out.println(emp);
            }
        }
    }



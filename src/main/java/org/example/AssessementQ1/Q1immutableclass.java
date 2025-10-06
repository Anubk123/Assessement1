package org.example.AssessementQ1;

    public class Q1immutableclass{

        // Immutable Employee class
        public static final class Employee {
            private final int id;
            private final String name;
            private final double salary;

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

            // Override toString
            @Override
            public String toString() {
                return "Employee{id=" + id + ", name='" + name + "', salary=" + salary + "}";
            }

            // Override equals
            @Override
            public boolean equals(Object obj) {
                if (this == obj) return true;
                if (obj == null || getClass() != obj.getClass()) return false;
                Employee employee = (Employee) obj;
                return id == employee.id &&
                        Double.compare(employee.salary, salary) == 0 &&
                        name.equals(employee.name);
            }

            // Override hashCode
            @Override
            public int hashCode() {
                int result = Integer.hashCode(id);
                result = 31 * result + name.hashCode();
                result = 31 * result + Double.hashCode(salary);
                return result;
            }
        }

        // Main method to test Employee class
        public static void main(String[] args) {
            Employee emp1 = new Employee(101, "Alice", 75000.0);
            Employee emp2 = new Employee(102, "Bob", 82000.0);
            Employee emp3 = new Employee(101, "Alice", 75000.0);

            System.out.println(emp1);
            System.out.println(emp2);
            System.out.println("emp1 equals emp3? " + emp1.equals(emp3));
            System.out.println("emp1 hashCode: " + emp1.hashCode());
            System.out.println("emp3 hashCode: " + emp3.hashCode());
        }
    }



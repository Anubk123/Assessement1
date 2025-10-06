package org.example.AssessementQ1;


    // Abstract class Shape
    abstract class Shape {
        // Abstract method for calculating area
        public abstract double area();

        // Abstract method for calculating perimeter
        public abstract double perimeter();
    }

    // Circle class extending Shape
    class Circle extends Shape {
        private double radius;

        // Constructor
        public Circle(double radius) {
            this.radius = radius;
        }

        // Implement area method
        @Override
        public double area() {
            return Math.PI * radius * radius;
        }

        // Implement perimeter method
        @Override
        public double perimeter() {
            return 2 * Math.PI * radius;
        }
    }

    // Rectangle class extending Shape
    class Rectangle extends Shape {
        private double length;
        private double width;

        // Constructor
        public Rectangle(double length, double width) {
            this.length = length;
            this.width = width;
        }

        // Implement area method
        @Override
        public double area() {
            return length * width;
        }

        // Implement perimeter method
        @Override
        public double perimeter() {
            return 2 * (length + width);
        }
    }

    // Main class to test the shapes
    public class Q5ShapeTest {
        public static void main(String[] args) {
            // Create Circle object
            Shape circle = new Circle(7.0);
            System.out.println("Circle Area: " + circle.area());
            System.out.println("Circle Perimeter: " + circle.perimeter());

            // Create Rectangle object
            Shape rectangle = new Rectangle(5.0, 3.0);
            System.out.println("\nRectangle Area: " + rectangle.area());
            System.out.println("Rectangle Perimeter: " + rectangle.perimeter());
        }
    }



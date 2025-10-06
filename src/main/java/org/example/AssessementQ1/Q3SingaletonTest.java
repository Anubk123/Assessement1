package org.example.AssessementQ1;

public class Q3SingaletonTest {


        // Singleton class
        public static class Singleton {
            // Volatile keyword ensures visibility of changes across threads
            private static volatile Singleton instance = null;

            // Private constructor to prevent instantiation
            private Singleton() {
                System.out.println("Singleton instance created");
            }

            // Method to get the instance with double-checked locking
            public static Singleton getInstance() {
                if (instance == null) { // First check (no locking)
                    synchronized (Singleton.class) {
                        if (instance == null) { // Second check (with locking)
                            instance = new Singleton();
                        }
                    }
                }
                return instance;
            }

            public void showMessage() {
                System.out.println("Hello from Singleton! Instance: " + this.hashCode());
            }
        }

        // Test Singleton with multiple threads
        public static void main(String[] args) {
            Runnable task = () -> {
                Singleton singleton = Singleton.getInstance();
                singleton.showMessage();
            };

            // Create multiple threads to test thread-safety
            Thread t1 = new Thread(task);
            Thread t2 = new Thread(task);
            Thread t3 = new Thread(task);

            t1.start();
            t2.start();
            t3.start();
        }
    }



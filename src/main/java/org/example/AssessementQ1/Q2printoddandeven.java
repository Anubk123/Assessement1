package org.example.AssessementQ1;

    public class Q2printoddandeven {
        private static final int MAX = 20;
        private int number = 1;

        // Shared object for synchronization
        private final Object lock = new Object();

        public static void main(String[] args) {
            Q2printoddandeven printer = new Q2printoddandeven();

            Thread oddThread = new Thread(() -> printer.printOdd(), "OddThread");
            Thread evenThread = new Thread(() -> printer.printEven(), "EvenThread");

            oddThread.start();
            evenThread.start();
        }

        // Method for odd numbers
        public void printOdd() {
            while (number <= MAX) {
                synchronized (lock) {
                    if (number % 2 == 1) {
                        System.out.println(Thread.currentThread().getName() + " - " + number);
                        number++;
                        lock.notify(); // Wake up even thread
                    } else {
                        try {
                            lock.wait(); // Wait for even thread
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    }
                }
            }
        }

        // Method for even numbers
        public void printEven() {
            while (number <= MAX) {
                synchronized (lock) {
                    if (number % 2 == 0) {
                        System.out.println(Thread.currentThread().getName() + " - " + number);
                        number++;
                        lock.notify(); // Wake up odd thread
                    } else {
                        try {
                            lock.wait(); // Wait for odd thread
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    }
                }
            }
        }
    }



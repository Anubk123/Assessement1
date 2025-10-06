package org.example.AssessementQ1;


    import java.util.concurrent.*;

    // Producer class
    class Producer implements Runnable {
        private final BlockingQueue<Integer> queue;
        private final int productionLimit;

        public Producer(BlockingQueue<Integer> queue, int productionLimit) {
            this.queue = queue;
            this.productionLimit = productionLimit;
        }

        @Override
        public void run() {
            try {
                for (int i = 1; i <= productionLimit; i++) {
                    System.out.println("Produced: " + i);
                    queue.put(i); // waits if the queue is full
                    Thread.sleep(100); // Simulate time to produce
                }
                queue.put(-1); // Sentinel value to signal end of production
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    // Consumer class
    class Consumer implements Runnable {
        private final BlockingQueue<Integer> queue;

        public Consumer(BlockingQueue<Integer> queue) {
            this.queue = queue;
        }

        @Override
        public void run() {
            try {
                while (true) {
                    int item = queue.take(); // waits if queue is empty
                    if (item == -1) { // End signal
                        break;
                    }
                    System.out.println("Consumed: " + item);
                    Thread.sleep(150); // Simulate time to consume
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    // Main class to run the Producer-Consumer
    public class Q8ProducerConsumerDemo {
        public static void main(String[] args) {
            int capacity = 5;
            int productionLimit = 10;

            // Shared BlockingQueue with fixed capacity
            BlockingQueue<Integer> queue = new ArrayBlockingQueue<>(capacity);

            // Create producer and consumer
            Thread producerThread = new Thread(new Producer(queue, productionLimit));
            Thread consumerThread = new Thread(new Consumer(queue));

            // Start threads
            producerThread.start();
            consumerThread.start();
        }
    }



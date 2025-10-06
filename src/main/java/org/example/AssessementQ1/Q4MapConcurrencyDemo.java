package org.example.AssessementQ1;


import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

    public class Q4MapConcurrencyDemo {

        // Shared maps
        static Map<Integer, String> hashMap = new HashMap<>();
        static Map<Integer, String> concurrentHashMap = new ConcurrentHashMap<>();

        public static void main(String[] args) throws InterruptedException {
            System.out.println("Starting threads for HashMap and ConcurrentHashMap...");

            // Threads using HashMap (not thread-safe)
            Thread hashMapWriter1 = new Thread(() -> writeToMap(hashMap, "HashMap-Writer1"));
            Thread hashMapWriter2 = new Thread(() -> writeToMap(hashMap, "HashMap-Writer2"));

            // Threads using ConcurrentHashMap (thread-safe)
            Thread concurrentMapWriter1 = new Thread(() -> writeToMap(concurrentHashMap, "CHMap-Writer1"));
            Thread concurrentMapWriter2 = new Thread(() -> writeToMap(concurrentHashMap, "CHMap-Writer2"));

            // Start threads
            hashMapWriter1.start();
            hashMapWriter2.start();
            concurrentMapWriter1.start();
            concurrentMapWriter2.start();

            // Wait for all threads to finish
            hashMapWriter1.join();
            hashMapWriter2.join();
            concurrentMapWriter1.join();
            concurrentMapWriter2.join();

            // Display results
            System.out.println("\nFinal size of HashMap: " + hashMap.size());
            System.out.println("Final size of ConcurrentHashMap: " + concurrentHashMap.size());

            System.out.println("\nContents of ConcurrentHashMap:");
            concurrentHashMap.forEach((k, v) -> System.out.println(k + " => " + v));

            System.out.println("\nContents of HashMap (may be inconsistent):");
            hashMap.forEach((k, v) -> System.out.println(k + " => " + v));
        }

        // Write data to map
        public static void writeToMap(Map<Integer, String> map, String threadName) {
            for (int i = 0; i < 1000; i++) {
                map.put(i, threadName);
            }
        }
    }



package org.example;

import java.time.Duration;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

public class _Semaphore {
    static Random rand = new Random();
    static ExecutorService executor = Executors.newFixedThreadPool(5);

    public static void main(String[] args) {
        Semaphore semaphore = new Semaphore(2);
        List<String> names = List.of("p1", "p2", "p3", "p4", "p5", "p6", "p7");

        names.forEach(name -> executor.submit(new Person(name, semaphore)));

        executor.shutdown();
    }

    static class Person implements Runnable {
        Semaphore bouncer;
        String name;

        public Person(String name, Semaphore bouncer) {
            this.name = name;
            this.bouncer = bouncer;
        }

        @Override
        public void run() {

            try {
                if (bouncer.tryAcquire(5, TimeUnit.SECONDS)) {
                    try {
                        haveFun();
                    } finally {
                        bouncer.release();
                    }
                } else {
                    System.out.println("Line was too long. Person " + name + " left.");
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

        }

        void haveFun() {
            int seconds = rand.nextInt(3, 6);
            System.out.println("Person " + name + " will have fun for " + seconds + " seconds.");
            try {
                Thread.sleep(seconds * 1000L);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("Person " + name + " had fun.");
        }

    }
}

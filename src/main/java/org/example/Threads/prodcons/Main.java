package org.example.Threads.prodcons;

import java.util.Random;
import java.util.Scanner;
import java.util.concurrent.Semaphore;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static Random rand = new Random();

    public static void main(String[] args) {
        Semaphore full = new Semaphore(0);
        Semaphore empty = new Semaphore(1);
        Item[] shared = new Item[1];

        Thread producerThread = new Thread(new MyProducer(full, empty, shared));
        producerThread.setName("Producer");
        Thread consumerThread = new Thread(new MyConsumer(full, empty, shared));
        consumerThread.setName("Consumer");


        consumerThread.start();
        producerThread.start();
    }

    static class MyProducer implements Runnable {
        Semaphore full;
        Semaphore empty;
        Item[] shared;

        public MyProducer(Semaphore full, Semaphore empty, Item[] shared) {
            this.full = full;
            this.empty = empty;
            this.shared = shared;
        }

        @Override
        public void run() {
            while (true) {
                try {
                    empty.acquire();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                produce();
                full.release();
            }

        }

        void produce() {
            int id = rand.nextInt();
            System.out.println("Producing item " + id);
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            shared[0] = new Item(id);
            System.out.println(shared[0] + " produced.");
        }

    }

    static class MyConsumer implements Runnable {
        Semaphore full;
        Semaphore empty;
        Item[] shared;

        public MyConsumer(Semaphore full, Semaphore empty, Item[] shared) {
            this.full = full;
            this.empty = empty;
            this.shared = shared;
        }

        @Override
        public void run() {
            while (true) {
                try {
                    full.acquire();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                consume();
                empty.release();
            }
        }

        void consume() {
            if (shared[0] == null) {
                System.out.println("Item is null");
                return;
            }

            System.out.println("Consuming " + shared[0]);
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println(shared[0] + " consumed.\n");
        }
    }

    static class Item {
        int id;

        public Item(int id) {
            this.id = id;
        }

        @Override
        public String toString() {
            return "Item{" +
                    "id=" + id +
                    '}';
        }
    }


}

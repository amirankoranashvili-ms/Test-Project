package org.example.Threads.prodcons;

import java.util.Random;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class BetterMain {
    static Random rand = new Random();

    public static void main(String[] args) {
        BlockingQueue<Item> queue = new ArrayBlockingQueue<>(1);

        Thread producerThread = new Thread(new MyProducer(queue));
        producerThread.setName("Producer");
        Thread consumerThread = new Thread(new MyConsumer(queue));
        consumerThread.setName("Consumer");

        producerThread.start();
        consumerThread.start();
    }

    static class MyProducer implements Runnable {
        BlockingQueue<Item> queue;

        public MyProducer(BlockingQueue<Item> queue) {
            this.queue = queue;
        }

        @Override
        public void run() {
            while (true) {
                try {
                    Item item = produce();
                    queue.put(item);
                    System.out.println(item + " Produced and put in queue.");
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        }

        Item produce() {
            int id = rand.nextInt(100);
            System.out.println("Producing item " + id + "...");
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            return new Item(id);
        }
    }

    static class MyConsumer implements Runnable {
        BlockingQueue<Item> queue;

        public MyConsumer(BlockingQueue<Item> queue) {
            this.queue = queue;
        }

        @Override
        public void run() {
            while (true) {
                try {
                    Item item = queue.take();
                    consume(item);
                    System.out.println(item + " Consumed.");
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        }

        void consume(Item item) {
            System.out.println("Consuming " + item + "...");
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    static class Item {
        int id;

        public Item(int id) {
            this.id = id;
        }

        @Override
        public String toString() {
            return "Item{id=" + id + '}';
        }
    }
}

package org.example.Threads;

import java.util.Arrays;
import java.util.Scanner;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Cond {

    public static void main(String[] args) {
        Lock lock = new ReentrantLock();
        Condition condition = lock.newCondition();
        String[] shared = new String[2];

        Thread checkerThread = new Thread(new Checker(lock, condition, shared));
        checkerThread.setName("checkerThread");

        Thread providerThread = new Thread(new Provider(lock, condition, shared));
        providerThread.setName("providerThread");


        checkerThread.start();
        providerThread.start();

    }

    static Scanner scanner = new Scanner(System.in);

    static class Checker implements Runnable {
        Lock lock;
        Condition cond;
        String[] shared;

        public Checker(Lock lock, Condition cond, String[] shared) {
            this.lock = lock;
            this.cond = cond;
            this.shared = shared;
        }

        @Override
        public void run() {

            while (true) {

                lock.lock();
                System.out.println(Thread.currentThread().getName() + " locked.");
                try {
                    System.out.println("Checking shared");
                    while (shared[0] == null || shared[1] == null) {
                        cond.await();
                    }
                    System.out.println("Shared check and is present");
                } catch (InterruptedException e) {
                    e.printStackTrace();
                } finally {
                    lock.unlock();
                    System.out.println(Thread.currentThread().getName() + " unlocked.");
                }

                doSomething();
            }
        }

        void doSomething() {
            System.out.println(Arrays.toString(shared));
        }
    }

    static class Provider implements Runnable {
        Lock lock;
        Condition cond;
        String[] shared;

        public Provider(Lock lock, Condition cond, String[] shared) {
            this.lock = lock;
            this.cond = cond;
            this.shared = shared;
        }

        @Override
        public void run() {
            while (true) {
                lock.lock();
                System.out.println(Thread.currentThread().getName() + " locked.");
                try {

                    System.out.print("What is your name?\n> ");
                    shared[0] = scanner.nextLine();
                    System.out.print("What is your surname?\n> ");
                    shared[1] = scanner.nextLine();

                    cond.signal();

                } finally {
                    lock.unlock();
                    System.out.println(Thread.currentThread().getName() + " unlocked.");
                }
            }
        }
    }


}

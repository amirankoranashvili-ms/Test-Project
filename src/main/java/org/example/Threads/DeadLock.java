package org.example.Threads;

public class DeadLock {

    public static void main(String[] args) {
        Intersection intersection = new Intersection();
        Thread a = new Thread(new TrainA(intersection));
        Thread b = new Thread(new TrainB(intersection));

        a.start();
        b.start();
    }


    static class TrainB implements Runnable {
        Intersection intersection;

        public TrainB(Intersection intersection) {
            this.intersection = intersection;
        }

        @Override
        public void run() {
            while (true) {
                try {
                    Thread.sleep(5);
                    intersection.takeRoadB();
                } catch (InterruptedException e) {

                }
            }
        }
    }

    static class TrainA implements Runnable {
        Intersection intersection;

        public TrainA(Intersection intersection) {
            this.intersection = intersection;
        }

        @Override
        public void run() {
            while (true) {
                try {
                    Thread.sleep(5);
                    intersection.takeRoadA();
                } catch (InterruptedException e) {

                }
            }
        }
    }

    static class Intersection {
        private final Object roadALock = new Object();
        private final Object roadBLock = new Object();

        void takeRoadA() throws InterruptedException {
            synchronized (roadALock) {
                System.out.println("Thread " + Thread.currentThread().getName() + " is taking road A.");
                synchronized (roadBLock) {
                    System.out.println("Thread " + Thread.currentThread().getName() + " is passing road A.");
                    Thread.sleep(500);
                    Thread.currentThread().interrupt();
                }
            }
        }

        void takeRoadB() throws InterruptedException {
            synchronized (roadALock) {
                System.out.println("Thread " + Thread.currentThread().getName() + " is taking road B.");
                synchronized (roadBLock) {
                    System.out.println("Thread " + Thread.currentThread().getName() + " is passing road B.");
                    Thread.sleep(500);
                }
            }
        }

    }
}

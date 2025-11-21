package org.example.Threads;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Latch {
    static ExecutorService executor = Executors.newFixedThreadPool(3);

    public static void main(String[] args) {
        CountDownLatch countDownLatch = new CountDownLatch(3);

        executor.submit(new Rocket(countDownLatch));
        executor.submit(new FuelSystem(countDownLatch));
        executor.submit(new HydraulicSystem(countDownLatch));
        executor.submit(new AirSystem(countDownLatch));

        executor.shutdown();
    }

    static class Rocket implements Runnable {
        CountDownLatch countDownLatch;

        Rocket(CountDownLatch countDownLatch) {
            this.countDownLatch = countDownLatch;
        }

        @Override
        public void run() {
            try {
                System.out.println("> Initializing rocket systems...");
                countDownLatch.await();
                System.out.println(">>> Rocket Ignited <<<");
            } catch (InterruptedException e) {
            }
        }
    }

    static class FuelSystem implements Runnable {
        CountDownLatch countDownLatch;

        FuelSystem(CountDownLatch countDownLatch) {
            this.countDownLatch = countDownLatch;
        }

        @Override
        public void run() {
            try {
                System.out.println("Initializing fuel systems...");
                Thread.sleep(2000);
                System.out.println("Fuel systems initialized.");
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            countDownLatch.countDown();
        }
    }

    static class HydraulicSystem implements Runnable {
        CountDownLatch countDownLatch;

        HydraulicSystem(CountDownLatch countDownLatch) {
            this.countDownLatch = countDownLatch;
        }

        @Override
        public void run() {
            try {
                System.out.println("Initializing hydraulic systems...");
                Thread.sleep(4000);
                System.out.println("Hydraulic systems initialized.");
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            countDownLatch.countDown();
        }
    }

    static class AirSystem implements Runnable {
        CountDownLatch countDownLatch;

        AirSystem(CountDownLatch countDownLatch) {
            this.countDownLatch = countDownLatch;
        }

        @Override
        public void run() {
            try {
                System.out.println("Initializing air systems...");
                Thread.sleep(6000);
                System.out.println("Air systems initialized.");
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            countDownLatch.countDown();
        }
    }

}

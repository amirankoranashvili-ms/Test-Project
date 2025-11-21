package org.example.Threads;

import java.util.List;
import java.util.Random;
import java.util.concurrent.*;

public class _Barrier {
    static Random random = new Random();
    static ExecutorService executor = Executors.newFixedThreadPool(7);
    static Runnable runnable = () -> System.out.println("Data has been Flushed.");

    public static void main(String[] args) {
        CyclicBarrier barrier = new CyclicBarrier(4, runnable);
        List<Integer> ids = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15);
        ids.forEach(id -> executor.submit(new Data(barrier, id)));

        executor.shutdown();
    }

    static class Data implements Runnable {
        CyclicBarrier barrier;
        int id;

        public Data(CyclicBarrier barrier, int id) {
            this.barrier = barrier;
            this.id = id;
        }

        @Override
        public void run() {
            arrive();
        }

        void arrive() {
            try {
                Thread.sleep(random.nextInt(3, 6) * 1000L);
                System.out.println("Data has arrived.");
                barrier.await(10, TimeUnit.SECONDS);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            } catch (BrokenBarrierException e) {
                e.printStackTrace();
            } catch (TimeoutException e) {
                System.out.println("Data has timed out.");
            }
        }
    }

}

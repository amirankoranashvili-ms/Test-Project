package org.example.Threads;

public class VolatileTest {

    public static void main(String[] args) throws InterruptedException {
        SharedClass s = new SharedClass();
        Thread incrementor = new Thread(() -> {
            for (int i = 0; i < 10000000; i++) {
                s.increment();
            }
        });

        Thread checker = new Thread(() -> {
            for (int i = 0; i < 10000000; i++) {
                s.checkDataRace();
            }
        });

        incrementor.start();
        checker.start();
        incrementor.join();
        checker.join();

        System.out.println(SharedClass.dataRaceCounter);
    }

    static class SharedClass {
        static int dataRaceCounter = 0;
        private int x;
        private volatile int y;

        /*
        * If both are volatile it works.
        * If only x is volatile it doesn't work.
        * If only y is volatile it works ONLY if we check y first (y > x) not (x < y)
        * */

        public void increment() {
            x++;
            y++;
        }

        public void checkDataRace() {
            if (x < y) {
                dataRaceCounter++;
                System.out.println("y > x detected!");
            }
        }
    }
}

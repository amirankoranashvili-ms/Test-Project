package org.example.Threads;

import java.time.Instant;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class VaultGame {

    public static final int MAX_PASS = 9999;
    public static final int DELAY_MS = 1;
    public static final int BOMB_COUNTDOWN_S = 5;

    public static void main(String[] args) {
        Random random = new Random();
        Vault vault = new Vault(random.nextInt(MAX_PASS));

        List<Thread> threads = new ArrayList<>();
        threads.add(new AscendingHackerThread(vault));
        threads.add(new DescendingHackerThread(vault));
        threads.add(new SelfDestructThread(BOMB_COUNTDOWN_S));

        threads.forEach(Thread::start);
    }

    static String getCurrentTimestamp() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss SSS");
        LocalTime currentTime = LocalTime.now();
        return "[" + currentTime.format(formatter) + "]";
    }

    static class Vault {
        private final int password;

        public Vault(int password) {
            this.password = password;
        }

        public boolean isCorrect(int guess) {
            try {
                Thread.sleep(DELAY_MS);
            } catch (InterruptedException e) {
                System.err.println(e.getMessage());
            }
            return guess == password;
        }

    }

    static abstract class HackerThread extends Thread {
        protected Vault vault;

        public HackerThread(Vault vault) {
            this.vault = vault;
            this.setPriority(Thread.MAX_PRIORITY);
        }

        @Override
        public void start() {
            System.out.println(getCurrentTimestamp() + " Starting thread " + this.getName());
            super.start();
        }

    }

    static class AscendingHackerThread extends HackerThread {

        public  AscendingHackerThread(Vault vault) {
            super(vault);
            this.setName("AscendingHackerThread");
        }

        @Override
        public void run() {
            System.out.println(getCurrentTimestamp() + " Running thread " + this.getName());
            for (int i = 0; i <= MAX_PASS; i++) {
                if (vault.isCorrect(i)) {
                    System.out.println(getCurrentTimestamp() + " " + this.getName() + ": guessed the password " + i);
                    System.exit(0);
                }
            }
        }

    }

    static class DescendingHackerThread extends HackerThread {

        public  DescendingHackerThread(Vault vault) {
            super(vault);
            this.setName("DescendingHackerThread");
        }

        @Override
        public void run() {
            System.out.println(getCurrentTimestamp() + " Running thread " + this.getName());
            for (int i = MAX_PASS; i >= 0; i--) {
                if (vault.isCorrect(i))  {
                    System.out.println(getCurrentTimestamp() + " " + this.getName() + ": guessed the password " + i);
                    System.exit(0);
                }
            }
        }


    }

    static class SelfDestructThread extends Thread {
        private int countdown = 10;

        public SelfDestructThread(int countdown) {
            this.countdown = countdown;
            this.setName("Bomb");
            this.setPriority(Thread.MAX_PRIORITY);
        }

        @Override
        public void start() {
            System.out.println(getCurrentTimestamp() + " Starting thread " + this.getName());
            super.start();
        }

        @Override
        public void run() {
            while (countdown > 0) {
                System.out.println(getCurrentTimestamp() + " " + countdown--);
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    System.err.println(e.getMessage());
                }
            }
            System.out.println(getCurrentTimestamp() + " Thread " + this.getName() + " self destructed.");
            System.exit(0);
        }
    }
}

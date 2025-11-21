package org.example.Threads;

public class Test {
    public static final int DELAY = 100;
    public static void main(String[] args) throws InterruptedException {
        BankAccount ba = new BankAccount();
        Thread t1 = new PersonThread(ba);
        Thread t2 = new PersonThread(ba);

        t1.start();
        t2.start();

        t1.notify();

        Thread.interrupted();
        t1.isInterrupted();


        System.out.println("Before Join");
        Thread.yield();
        System.out.println("After Join");
    }


    static class BankAccount {
        private int balance = 1000;

        synchronized void withdraw(int amount) {
            if (balance >= amount) {
                System.out.println("Processing...");
                try {
                    Thread.sleep(DELAY);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                balance -= amount;
                System.out.println("Withdraw Successful. Current balance: " + balance);
            } else {
                System.out.println("Insufficient funds");
            }
        }
    }

    static class PersonThread extends Thread {
        BankAccount bankAccount;

        public PersonThread(BankAccount bankAccount) {
            this.bankAccount = bankAccount;
        }

        @Override
        public void run() {
            System.out.println("Attempting withdraw...");
            bankAccount.withdraw(1000);
        }
    }
}

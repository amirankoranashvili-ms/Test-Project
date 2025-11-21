package org.example.Threads;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;

public class MultiTask {

    public static void main(String[] args) throws InterruptedException {
        Thread t = new Thread(() -> {
            System.out.println(Thread.currentThread().getName());
            System.out.println("running...");
        });


        t.start();
        Thread.sleep(1000);
        t.wait();
        t.setUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() {
            @Override
            public void uncaughtException(Thread t, Throwable e) {

            }
        });
    }


}

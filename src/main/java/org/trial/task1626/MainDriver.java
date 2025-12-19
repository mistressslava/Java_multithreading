package org.trial.task1626;

import org.trial.Main;

import java.time.Duration;
import java.time.Instant;

public class MainDriver {
    public static int number = 5;

    public static void main(String[] args) {
        new Thread(new CountdownRunnable(), "Зменшуємо").start();
        new Thread(new CountUpRunnable(), "Зільшуємо").start();

    }

    public static class CountUpRunnable implements Runnable{
        private int countIndexUp;

        @Override
        public void run() {
            // Instant start = Instant.now();
            try {
                while (true) {
                    ++countIndexUp;
                    System.out.println(this);
                    Thread.sleep(500);
                    if (countIndexUp == number) {
                        // Instant end = Instant.now();
                        return;
                    }
                }
            } catch (InterruptedException e) {

            }
        }

        @Override
        public String toString() {
            return Thread.currentThread().getName() + ": " + countIndexUp;
        }
    }


    public static class CountdownRunnable implements Runnable {
        private int countIndexDown = MainDriver.number;
        @Override
        public void run() {
            try {
                while (true) {
                    System.out.println(this);
                    countIndexDown -= 1;
                    if (countIndexDown == 0) return;
                    Thread.sleep(500);
                }
            } catch (InterruptedException e) {

            }
        }

        @Override
        public String toString() {
            return Thread.currentThread().getName() + ": " + countIndexDown;
        }
    }
}

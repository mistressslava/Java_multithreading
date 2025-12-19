package org.trial.task1622;

public class MainDriver {
    public volatile static int COUNT = 4;

    public static void main(String[] args) throws InterruptedException {
        for (int i = 0; i < COUNT; i++) {
            new SleepingThread().join();
        }

        // Thread.setDefaultUncaughtExceptionHandler(new MyUncaughtExceptionHandler());
        Thread.currentThread().interrupt();
    }

    public static class SleepingThread extends Thread {
        private static volatile int threadCount = 0;
        private volatile int countdownIndex = COUNT;

        public SleepingThread() {
            super(String.valueOf(++threadCount));
            start();
        }

        @Override
        public void run() {
            while (true) {
                System.out.println(this);
                if (--countdownIndex == 0) return;
                try {
                    Thread.sleep(10);
                } catch (InterruptedException e) {
                    System.out.println("Потік перервано");
                }
            }
        }

        @Override
        public String toString() {
            return "#" + getName() + ": " + countdownIndex;
        }
    }

//    public static class MyUncaughtExceptionHandler implements Thread.UncaughtExceptionHandler {
//        @Override
//        public void uncaughtException(Thread t, Throwable e) {
//            System.out.println("Потік перервано");
//        }
//    }
}

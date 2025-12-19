package org.trial.task1628;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class MainDriver {
    public static volatile AtomicInteger readStringCount = new AtomicInteger(0);
    public static volatile BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

    public static void main(String[] args) throws IOException {
        try {
            //read count of strings
            int count = Integer.parseInt(reader.readLine());

            //init threads
            ReaderThread consoleReader1 = new ReaderThread();
            ReaderThread consoleReader2 = new ReaderThread();
            ReaderThread consoleReader3 = new ReaderThread();

            consoleReader1.start();
            consoleReader2.start();
            consoleReader3.start();

            while (count > readStringCount.get()) {
            }

            System.out.println("#1:" + consoleReader1);
            System.out.println("#2:" + consoleReader2);
            System.out.println("#3:" + consoleReader3);

        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            reader.close();
        }

    }

    public static class ReaderThread extends Thread {
        private List<String> result = new ArrayList<>();

        @Override
        public void run() {
            try {
                while (!isInterrupted()) {
                    String line = reader.readLine();

                    if (line == null)
                        continue;

                    synchronized (MainDriver.class) {
                        result.add(line);
                        readStringCount.incrementAndGet();
                    }
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        @Override
        public String toString() {
            return result.toString();
        }

    }

}

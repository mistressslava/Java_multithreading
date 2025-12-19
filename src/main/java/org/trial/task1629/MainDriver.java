package org.trial.task1629;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class MainDriver {

    public static volatile BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

    public static void main(String[] args) throws InterruptedException {
        Read3Strings t1 = new Read3Strings();
        Read3Strings t2 = new Read3Strings();

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        t1.printResult();
        t2.printResult();
    }

    public static class Read3Strings extends Thread {

        private List<String> list = new ArrayList<>(3);

        @Override
        public void run() {
            try {
                String line1 = reader.readLine();
                String line2 = reader.readLine();
                String line3 = reader.readLine();

                list.add(line1);
                list.add(line2);
                list.add(line3);


            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        public void printResult() {
            for (String line : list) {
                System.out.print(line + " ");
            }
            System.out.println();
        }
    }
}

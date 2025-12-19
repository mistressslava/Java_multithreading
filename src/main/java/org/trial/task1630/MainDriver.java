package org.trial.task1630;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class MainDriver {
    public static String firstFileName;
    public static String secondFileName;

    static {
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));) {
            firstFileName = reader.readLine();
            secondFileName = reader.readLine();
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    public static void main(String[] args) throws InterruptedException {
        systemOurPrintln(firstFileName);
        systemOurPrintln(secondFileName);
    }

    public static void systemOurPrintln(String fileName) throws InterruptedException {
        ReadFileInterface f = new ReadFileThread();
        f.setFileName(fileName);
        f.start();
        f.join();
        System.out.println(f.getFileContent());

    }

    public interface ReadFileInterface {

        void setFileName(String fullFileName);

        String getFileContent();

        void join() throws InterruptedException;

        void start();
    }

    public static class ReadFileThread extends Thread implements ReadFileInterface {

        private String fileName;
        private StringBuilder result = new StringBuilder();

        @Override
        public void run() {

            while (!isInterrupted()) {
                try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {

                    String line;

                    while ((line = reader.readLine()) != null) {
                        result.append(line).append(" ");
                    }

                    interrupt();
                    break;


                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }

        @Override
        public void setFileName(String fullFileName) {
            this.fileName = fullFileName;
        }

        @Override
        public String getFileContent() {
            return result.toString();
        }
    }
}

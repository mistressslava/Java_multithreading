package org.trial.task1800;

import java.io.*;

public class Main {
    public static void main(String[] args) {

        try (FileInputStream inputStream = new FileInputStream("/Users/yaroslava/IdeaProjects/Multithreading/src/main/java/org/trial/task1800/data.txt")) {
            long sum = 0;

            while (inputStream.available() > 0) {
                int data = inputStream.read();
                sum += data;
            }
            System.out.println(sum);
        } catch (IOException e) {
            e.printStackTrace();
        }


        try (FileInputStream inputStream = new FileInputStream("/Users/yaroslava/IdeaProjects/Multithreading/src/main/java/org/trial/task1800/data.txt");
             FileOutputStream outputStream = new FileOutputStream("/Users/yaroslava/IdeaProjects/Multithreading/src/main/java/org/trial/task1800/output")) {

            while (inputStream.available() > 0) {
                int data = inputStream.read();
                outputStream.write(data);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

    }
}

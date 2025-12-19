package org.trial.task1802;

import java.io.*;

public class Main {
    public static void main(String[] args) {

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(System.in))) {

            String path = reader.readLine();

            assert path != null;
            try (FileInputStream inputStream = new FileInputStream(path)) {

                int min = Integer.MAX_VALUE;
                while (inputStream.available() > 0) {
                    int temp = inputStream.read();
                    if (temp < min) min = temp;
                }

                System.out.println(min);

            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

package org.trial.task1801;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) {
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(System.in))) {
            String path = reader.readLine();

            assert path != null;
            try (FileInputStream inputStream = new FileInputStream(path)) {

                int max = Integer.MIN_VALUE;
                while (inputStream.available() > 0) {
                    int temp = inputStream.read();
                    if (temp > max) {
                        max = temp;
                    }
                }
                System.out.println(max);
            }


        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

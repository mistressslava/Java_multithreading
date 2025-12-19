package org.trial.task1807;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) {
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(System.in))) {
            String fileName = reader.readLine();

            int commaCount = 0;

            try (FileInputStream fileInputStream = new FileInputStream(fileName)) {
                while (fileInputStream.available() > 0) {
                    if (fileInputStream.read() == 44) commaCount++;
                }
            }
            System.out.println(commaCount);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}

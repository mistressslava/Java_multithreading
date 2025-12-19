package org.trial.task1804;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        Map<Integer, Integer> byteCountMap = new HashMap<>();

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(System.in))) {

            String path = reader.readLine();

            try (FileInputStream inputStream = new FileInputStream(path)) {

                int byteRead;
                while ((byteRead = inputStream.available()) > 0) {
                    byteCountMap.put(byteRead, byteCountMap.getOrDefault(byteRead, 0) + 1);
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
            return;
        }

        int minCount = Integer.MAX_VALUE;

        for (int count : byteCountMap.values()) {
            if (count < minCount) {
                minCount = count;
            }
        }

        for (Map.Entry<Integer, Integer> entry : byteCountMap.entrySet()) {
            if (entry.getValue() == minCount) {
                System.out.print(entry.getKey() + " ");
            }
        }
    }
}

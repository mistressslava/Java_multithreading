package org.trial.task1803;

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

            assert path != null;
            try (FileInputStream inputStream = new FileInputStream(path)) {

                int byteRead;
                while ((byteRead = inputStream.read()) != -1) {
                    byteCountMap.put(byteRead, byteCountMap.getOrDefault(byteRead, 0) + 1);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        int maxCount = 0;
        for (int count : byteCountMap.values()) {
            if (count > maxCount) {
                maxCount = count;
            }
        }

        for (Map.Entry<Integer, Integer> entry : byteCountMap.entrySet()) {
            if (entry.getValue() == maxCount) {
                System.out.print(entry.getKey() + " ");
            }
        }
    }

}

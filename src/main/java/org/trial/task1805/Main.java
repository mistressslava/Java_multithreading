package org.trial.task1805;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Set;
import java.util.TreeSet;

public class Main {
    public static void main(String[] args) {

        Set<Integer> byteSet = new TreeSet<>();

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(System.in))) {
            String path = reader.readLine();

            assert path != null;
            try (FileInputStream inputStream = new FileInputStream(path)) {

                int byteRead;
                while ((byteRead = inputStream.read()) != -1) {
                    byteSet.add(byteRead);
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        for (Integer num : byteSet) {
            System.out.print(num + " ");
        }
    }
}

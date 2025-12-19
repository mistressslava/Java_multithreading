package org.trial.task1721;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class MainDriver {
    public static List<String> allLines = new ArrayList<>();
    public static List<String> forRemoveLines = new ArrayList<>();

    public static void main(String[] args) throws CorruptedDataException {
        MainDriver main = new MainDriver();
        main.joinData();
    }

    public void joinData() throws CorruptedDataException {
//        String file1 = "/Users/yaroslava/IdeaProjects/Multithreading/src/main/java/org/trial/task1721/file1";
//        String file2 = "/Users/yaroslava/IdeaProjects/Multithreading/src/main/java/org/trial/task1721/file2";

        String file1 = null;
        String file2 = null;

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(System.in))){
            file1 = reader.readLine();
            file2 = reader.readLine();
        } catch (IOException e) {
            e.printStackTrace();
        }

        if (file1 == null || file2 == null) {
            throw new CorruptedDataException();
        }

        synchronized (MainDriver.class) {
            List<String> tempAllLines = new ArrayList<>();
            List<String> tempForRemoveLines = new ArrayList<>();

            try (BufferedReader reader1 = new BufferedReader(new FileReader(file1))) {
                try (BufferedReader reader2 = new BufferedReader(new FileReader(file2))) {

                    String line;
                    while ((line = reader1.readLine()) != null) {
                        tempAllLines.add(line);
                    }

                    while ((line = reader2.readLine()) != null) {
                        tempForRemoveLines.add(line);
                    }

                    if (allLines.containsAll(forRemoveLines)) {
                        tempAllLines.removeAll(tempForRemoveLines);
                        allLines = tempAllLines;
                        forRemoveLines = tempForRemoveLines;
                    } else {
                        allLines.clear();
                        throw new CorruptedDataException();
                    }
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}

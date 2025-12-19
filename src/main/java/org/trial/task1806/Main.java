package org.trial.task1806;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
        FileInputStream inputStream = new FileInputStream("/Users/yaroslava/IdeaProjects/Multithreading/src/main/java/org/trial/task1806/file1");
        FileOutputStream outputStream = new FileOutputStream("/Users/yaroslava/IdeaProjects/Multithreading/src/main/java/org/trial/task1806/file2");

        if (inputStream.available() > 0) {
            byte[] buffer = new byte[inputStream.available()];
            int count = inputStream.read(buffer);
            outputStream.write(buffer, 0, count);
        }

        inputStream.close();
        outputStream.close();
    }
}

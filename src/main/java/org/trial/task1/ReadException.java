package org.trial.task1;

public class ReadException implements Runnable {
    @Override
    public void run() {
        throw new RuntimeException();
    }
}

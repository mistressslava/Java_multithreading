package org.trial.task1;

public class ReadExceptionCustomHandler implements Thread.UncaughtExceptionHandler {

    private String handleName;

    public ReadExceptionCustomHandler(String handleName) {
        this.handleName = handleName;
    }

    @Override
    public void uncaughtException(Thread t, Throwable e) {
        System.out.println(this + " Exception occurred in "
                            + t.getName() + ": " + e);
    }

    @Override
    public String toString() {
        return "ReadExceptionCustomHandler{" +
                "handleName='" + handleName + '\'' +
                '}';
    }
}

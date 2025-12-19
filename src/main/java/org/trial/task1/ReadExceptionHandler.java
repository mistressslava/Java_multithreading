package org.trial.task1;

public class ReadExceptionHandler implements Thread.UncaughtExceptionHandler {

    private String handlerName;

    public ReadExceptionHandler(String handlerName) {
        this.handlerName = handlerName;
    }

    @Override
    public void uncaughtException(Thread t, Throwable e) {
        System.out.println(this + " Exception caught in thread: "
                            + t.getName() + ": " + e);
    }

    @Override
    public String toString() {
        return "ReadExceptionHandler{" +
                "handlerName='" + handlerName + '\'' +
                '}';
    }
}

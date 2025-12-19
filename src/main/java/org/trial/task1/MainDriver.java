package org.trial.task1;

public class MainDriver {

    public static void main(String[] args) {

        //3rd way to handle uncaughtException-Overrides + Default Handler

        //1st way to handle uncaughtException-Default handler;

        Thread.setDefaultUncaughtExceptionHandler(
                new ReadExceptionHandler("defaultHandler")
        );

        //2nd way to handle uncaughtException-Overrides

        Thread thread1 = new Thread(new ReadException(), "t1");
        thread1.setUncaughtExceptionHandler(new ReadExceptionCustomHandler(
                "Custom-ExceptionHandler"
        ));


        Thread thread2 = new Thread(new ReadException(), "t2");

        thread1.start();
        thread2.start();

    }
}

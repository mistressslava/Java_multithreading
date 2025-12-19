package org.trial.task1701;

import java.util.ArrayList;
import java.util.List;

public class MainDriver {

    public static void main(String[] args) {
        new NoteThread().start();
        new NoteThread().start();
    }

    public static class Note {

        public static final List<String> notes = new ArrayList<>();

        public static void addNote(String note) {
            notes.add(0, note);
        }

        public static void removeNote(String threadName) {
            String note = notes.remove(0);

            if (note == null) {
                System.out.println("Інший потік видалив вашу нотатку");
            } else if (!note.startsWith(threadName)) {
                System.out.println("Поік [" + threadName + "] видалив чужу нотатку [" + note + "]");
            } else {
                System.out.println("Потік [" + threadName + "] видалив свою нотатку [" + note + "]");
            }
        }
    }

    public static class NoteThread extends Thread {

        @Override
        public void run() {
            for (int i = 0; i < 1000; i++) {
                Note.addNote(getName() + "-Note" + i);
                try {
                    Thread.sleep(1);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                Note.removeNote(getName());
            }
        }
    }
}

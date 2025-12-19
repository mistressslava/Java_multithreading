package org.trial.task1703;

import java.util.ArrayList;
import java.util.List;

public class MainDriver {
    public static void main(String[] args) {

    }

    public static class Note {
        public final List<String> notes = new ArrayList<>();

        public void addNote(int index, String note) {
            System.out.println("Зараз буде додано нотатку [" + note + "] На позицію " + index);

            synchronized (notes) {
                notes.add(index, note);
            }
            System.out.println("Вже додана нотатка [" + note + "]");
        }

        public void removeNote(int index) {
            System.out.println("Зараз буде видалено нотатку з позиції " + index);
            String note;
            synchronized (notes) {
                note = notes.remove(index);
            }
            System.out.println("Вже видалено нотатку [" + note + "] з позиції " + index);
        }
    }
}

package org.trial.task1711;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.Date;

public class MainDriver {
    public static final List<Person> allPeople = new ArrayList<>();

    static {
        allPeople.add(Person.createMale("Іванов Іван", new Date()));
        allPeople.add(Person.createMale("Петренко Петро", new Date()));  // сьогодні народився   id=1
    }

    public static String[] tokens;
    public static SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd/MM/yyyy");
    public static SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("dd-MMM-yyyy");

    public static void main(String[] args) throws ParseException {


        Scanner scan = new Scanner(System.in);
        tokens = scan.nextLine().split("\\s+");

        switch (args[0]) {
            case "-c":
                createPeople(tokens);
                break;
            case "-u":
                updatePeople(tokens);
                break;
            case "-d":
                deletePeople(tokens);
                break;
            case "-i":
                infoPeople(tokens);
                break;
            default:
                System.out.println("No such option");
        }
    }

    public static void createPeople(String[] args) throws ParseException {
        Person person = null;
        synchronized (allPeople) {
            for (int i = 1; i < args.length; i += 3) {
                String name = args[i];
                String gender = args[i + 1];
                Date birthDate = simpleDateFormat.parse(args[i + 2]);

                if (gender.equals("ч")) {
                    person = Person.createMale(name, birthDate);
                } else if (gender.equals("ж")) {
                    person = Person.createFemale(name, birthDate);
                }

                if (person != null) {
                    allPeople.add(person);
                    System.out.println(allPeople.size() - 1);
                }
            }
        }
    }

    public static void updatePeople(String[] args) throws ParseException {
        synchronized (allPeople) {
            Person person;
            for (int i = 1; i < args.length; i += 4) {
                int id = Integer.parseInt(args[i]);

                if (id < 0 || id >= allPeople.size()) {
                    continue;
                }

                person = allPeople.get(id);

                if (person == null) {
                    throw new IllegalArgumentException();
                }
                person.setName(args[i + 1]);
                person.setSex(getSex(args[i + 2]));
                person.setBirthDate(simpleDateFormat.parse(args[i + 3]));

                allPeople.set(id, person);
            }
        }
    }

    public synchronized static void deletePeople(String[] args) {
        Person person;
        for (int i = 1; i < args.length; i++) {
            int id = Integer.parseInt(args[i]);
            if (id < 0 || id >= allPeople.size()) {
                continue;
            }
            person = allPeople.get(id);
            person.setSex(null);
            person.setName(null);
            person.setBirthDate(null);
            allPeople.set(id, person);
        }
    }

    public synchronized static void infoPeople(String[] args) {
        Person person;
        for (int i = 1; i < args.length; i++) {
            int id = Integer.parseInt(args[i]);

            if (id < 0 || id >= allPeople.size()) {
                continue;
            }
            person = allPeople.get(id);
            System.out.println((person.getName() + " " + (person.getSex() == Sex.FEMALE ? "ж" : "ч") + " " + simpleDateFormat2.format(person.getBirthDate())));
        }
    }

    public synchronized static Sex getSex(String sexParam) {
        return sexParam.equals("ч") ? Sex.MALE : Sex.FEMALE;
    }
}

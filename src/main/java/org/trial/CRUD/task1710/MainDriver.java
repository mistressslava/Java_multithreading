package org.trial.CRUD.task1710;


// CRUD - Create, Read, Update, Delete
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

public class MainDriver {
    public static List<Person> allPeople = new ArrayList<>();
    public static String[] tokens;
    public static SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", Locale.ENGLISH);
    public static SimpleDateFormat newSdf = new SimpleDateFormat("dd-MMM-yyyy", Locale.ENGLISH);

    static {
        allPeople.add(Person.createFemale("Іванов Іван", new Date()));
        allPeople.add(Person.createMale("Петренко Петро", new Date()));
        allPeople.add(Person.createMale("Name", new Date(10/ 3 /2002)));
    }

    public static void main(String[] args) throws ParseException {

        Scanner scan = new Scanner(System.in);
        String text = scan.nextLine();
        tokens = text.split("\\s+");


        if (tokens.length < 2) {
            System.out.println("Неправильна кількість аргументів");
        }


        switch (tokens[0]) {
            case "-c":
                createPerson(tokens);
                break;
            case "-r":
                readPerson(tokens);
                break;
            case "-u":
                updatePerson(tokens);
                break;
            case "-d":
                deletePerson(tokens);
                break;
        }
    }

    private static void createPerson(String[] tokens) throws ParseException {
        Person person = null;
        if (Objects.equals(tokens[2], "ч")) {
            person = Person.createMale(tokens[1], sdf.parse(tokens[3]));
        } else if (Objects.equals(tokens[2], "ж")) {
            person = Person.createFemale(tokens[1], sdf.parse(tokens[3]));
        }

        if (person != null) {
            allPeople.add(person);
            System.out.println(allPeople.size() - 1);
        }
    }

    private static void readPerson(String[] tokens) {
        int index = Integer.parseInt(tokens[1]);
        Person person = allPeople.get(index);

        if (person != null) {
            System.out.println(person.getName() + " " + (person.getSex() == Sex.MALE ? "ч" : "ж") + " " + newSdf.format(person.getBirthDate()));
        }

//        String formattedDate = newSdf.format(person.getBirthDate());
//        String sex = null;
//        if (person.getSex() == Sex.MALE) {
//            sex = "ч";
//        } else if (person.getSex() == Sex.FEMALE) {
//            sex = "ж";
//        }
//        System.out.println(person.getName() + " " + sex + " " + formattedDate);
    }

    private static void updatePerson(String[] tokens) throws ParseException {
        int index = Integer.parseInt(tokens[1]);
        Person updatePerson = null;

        if (Objects.equals(tokens[3], "ч")) {
            updatePerson = Person.createMale(tokens[2], sdf.parse(tokens[4]));
        } else if (Objects.equals(tokens[3], "ж")) {
            updatePerson = Person.createFemale(tokens[2], sdf.parse(tokens[4]));
        }

        allPeople.set(index, updatePerson);
    }

    private static void deletePerson(String[] args) {
        int index = Integer.parseInt(args[1]);
        Person person = allPeople.get(index);
        person.setSex(null);
        person.setName(null);
        person.setBirthDate(null);

        allPeople.set(index, person);
    }
}

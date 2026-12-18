package BasicProblemSolving.java;

import java.util.ArrayList;

public class ArrayListClass {
    /*
     Create an ArrayList of 5 employee names and print all names.
     Insert a new employee at index 2.
     Update the employee at index 3.
     Remove an employee by name.
     Search whether a particular employee exists.
     */
    public static void main(String[] args) {
        ArrayList<String> names = new ArrayList<>();
        names.add("Sita");
        names.add("Soni");
        names.add("Simmi");
        names.add("Simran");
        names.add("Suman");
        System.out.println(names);

        names.add(2,"Replaced");
        System.out.println(names);

        names.set(3,"updated");
        System.out.println(names);

        names.remove("Suman");
        System.out.println(names);

        boolean isContain = names.contains("Sita");
        System.out.println(isContain);
    }
}

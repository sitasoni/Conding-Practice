package BasicProblemSolving.java;

import java.util.ArrayList;
import java.util.LinkedList;

public class LinkedListClass {
    /*
     Create a LinkedList of 5 integers and add an element at the beginning and end.
     Remove the first and last elements from the LinkedList.
     */
    public static void main(String[] args) {
        LinkedList<Integer> numbers = new LinkedList<>();
        numbers.add(5);
        numbers.add(15);
        numbers.add(25);
        numbers.add(35);
        numbers.add(50);

        numbers.addFirst(2);
        numbers.addLast(20);
        System.out.println(numbers);
        numbers.removeFirst();
        numbers.removeLast();
        System.out.println(numbers);
        System.out.println(numbers.getFirst());
        System.out.println(numbers.getLast());
    }
}

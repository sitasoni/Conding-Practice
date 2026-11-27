package BasicProblemSolving.string;

import java.util.HashMap;
import java.util.HashSet;

public class RemoveDuplicateCharacters {
    // Write a Java program to remove duplicate characters from a string
    // while preserving the original order of first occurrences.

    public static void main(String[] args) {
        String str = "Hello Java";
        HashSet<Character> set = new HashSet<>();
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if(set.add(ch)){
                result.append(ch);
            }
        }
        System.out.println("Result : " + result);
    }
}

package BasicProblemSolving.string;

public class RemoveSpecificCharacter {
    // Write a Java program to remove all occurrences of a given character from a string.
    public static void main(String[] args) {
        String str = "programming";
        char ch = 'm';

        System.out.println("Updated String: " + str.replace(String.valueOf(ch), ""));

        StringBuilder result = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == ch) {
                continue;
            }
            result.append(str.charAt(i));
        }
        System.out.println("Updated Using StringBuilder : " + result);

    }
}

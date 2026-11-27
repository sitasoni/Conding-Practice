package BasicProblemSolving.string;

import java.util.HashMap;

public class FirstNonRepeatingCharacter {
    // Find the first character that appears exactly once in a given string.

    public static void main(String[] args) {
        String str = "avav";
        HashMap<Character, Integer> map = new HashMap<>();
        boolean charFound = false;
        char firstChar = ' ';

        for(int i = 0 ; i < str.length(); i++){
            char ch = Character.toLowerCase(str.charAt(i));
            map.put(ch, map.getOrDefault(ch, 0)+1);
        }
        for(int i = 0 ; i < str.length(); i++) {
            char ch = Character.toLowerCase(str.charAt(i));
            if(map.get(ch) == 1){
                firstChar = ch;
                charFound = true;
                break;
            }
        }
        System.out.println(charFound? "First : " + firstChar : "No non-repeating character found");
    }
}

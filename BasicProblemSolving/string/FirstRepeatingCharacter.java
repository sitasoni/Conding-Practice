package BasicProblemSolving.string;

import java.util.HashMap;

public class FirstRepeatingCharacter {
    public static void main(String[] args) {
        String str = "jav";
        HashMap<Character, Integer> map = new HashMap<>();
        boolean hasRepeatingChar = false;
        char repeatingChar = ' ';

        for(int i = 0; i < str.length(); i++){
            char ch = Character.toLowerCase(str.charAt(i));
            if(Character.isLetter(ch)){
                map.put(ch, map.getOrDefault(ch,0)+1);
            }
        }
        for(int i = 0; i < str.length(); i++){
            char ch = Character.toLowerCase(str.charAt(i));
            if(Character.isLetter(ch) && map.get(ch) > 1){
              hasRepeatingChar = true;
              repeatingChar = ch;
              break;
            }
        }
        System.out.println(hasRepeatingChar ? "Repeating char : " + repeatingChar : "Not found any repeating char");
    }
}

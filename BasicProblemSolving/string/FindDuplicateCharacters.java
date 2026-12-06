package BasicProblemSolving.string;

import java.util.HashMap;

public class FindDuplicateCharacters {
    public static void main(String[] args) {
        String str = "Helloo";
        HashMap<Character, Integer> map = new HashMap<>();

        for(int i = 0; i< str.length(); i++){
            char ch = Character.toLowerCase(str.charAt(i));
            if(Character.isLetter(ch)) {
                map.put(ch, map.getOrDefault(ch, 0) + 1);
            }
        }
        for(Character ch : map.keySet()){
            if(map.get(ch) > 1) {
                System.out.println(ch + " : " + map.get(ch));
            }
        }
    }
}

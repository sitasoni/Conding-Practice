package BasicProblemSolving.string;


import java.util.HashMap;

public class CharacterFrequency {
    public static void main(String[] args) {
        HashMap<Character, Integer> map = new HashMap<>();
        String str = "Ohh Hello";

        for(int i = 0; i < str.length(); i++){
            char ch = Character.toLowerCase(str.charAt(i));
            if(Character.isLetter(ch)) {
//                if (map.containsKey(ch)) map.put(ch, map.get(ch) + 1);
//                else map.put(ch, 1);
                map.put(ch, map.getOrDefault(ch, 0) + 1);// simplified version of above 2 line
            }
        }
        for(Character ch : map.keySet()){
            System.out.println(ch + " : " + map.get(ch));
        }
    }
}

package BasicProblemSolving.string;

import java.util.HashMap;

public class AnagramStrings {
    //Write a Java program to check whether two strings are anagrams.
    //Two strings are anagrams if they contain the same characters with the same frequency,
    // but in a different order.

    // listen silent -> anagram

    public static void main(String[] args) {
        String str1 = "listene", str2 = "silente";
        boolean isAnagram = true;
        if (str1.length() != str2.length()) isAnagram = false;
        else {
            HashMap<Character, Integer> map = new HashMap<>();

            for (int i = 0; i < str1.length(); i++) {
                char ch = str1.charAt(i);
                map.put(ch, map.getOrDefault(ch, 0) + 1);
            }
            for (int i = 0; i < str2.length(); i++) {
                char ch = str2.charAt(i);
                if(!map.containsKey(ch) || map.get(ch) == 0){
                    break;
                }
                map.put(ch,map.get(ch)-1);
            }
            for(int count : map.values()){
                if (count != 0) {
                    isAnagram = false;
                    break;
                }
            }
        }
        System.out.println(isAnagram ? "Anagram" : "Not Anagram");
    }
}

package BasicProblemSolving.number;

import java.util.HashMap;

public class ElementFrequency {
    public static void main(String[] args) {
        int[] nums = {10, 20, 10, 30, 20, 10};
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        for(int num : map.keySet()){
            System.out.println(num + " : " + map.get(num));
        }
    }
}

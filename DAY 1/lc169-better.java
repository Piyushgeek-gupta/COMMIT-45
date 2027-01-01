//Hashmap Approach for Majority Element
//UNDERSTANING BASICS OF HASHMAPAS ALONG WITH getOrDefault() METHOD
//getOrDefault() METHOD IS USED TO GET THE VALUE ASSOCIATED WITH THE KEY IF IT EXISTS OTHERWISE IT RETURNS THE DEFAULT VALUE PROVIDED AS SECOND ARGUMENT
import java.util.HashMap;
class Solution {
    public int majorityElement(int[] nums) {

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);

            if (map.get(num) > nums.length / 2) {
                return num;
            }
        }

        return -1;
    }
}
//OPTIMAL SOLN USING MOORE'S VOTING ALGORITHM
//CORE CONCEPT OF MOORE'S VOTING ALGORITHM IS THAT IF WE HAVE A MAJORITY ELEMENT THEN IT WILL ALWAYS BE THE LAST ELEMENT LEFT AFTER PAIRING UP DIFFERENT ELEMENTS
//SO EACH TIME WE ENCOUNTER A DIFFERENT ELEMENT WE DECREMENT THE COUNT AND WHEN THE COUNT REACHES 0 WE CHANGE THE CANDIDATE TO THE CURRENT ELEMENT

class Solution {
    public int majorityElement(int[] nums) {

        int no = 0;
        int count = 0;

        for (int i = 0; i < nums.length; i++) {

            if (count == 0) {
                no = nums[i];
            }

            if (nums[i] == no) {
                count++;
            } else {
                count--;
            }
        }

        return no;
    }
}
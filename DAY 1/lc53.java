//KADANES ALGORITHM - SUBARRAY SUM PROBLEM
//CORE => IF THE SUM OF THE SUBARRAY IS NEGATIVE THEN IT WILL NOT CONTRIBUTE TO THE MAXIMUM SUM 
// SO WE RESET THE SUM TO 0 AND START A NEW SUBARRAY
public class lc53 {
    public int maxSubArray(int[] nums) {
        int sum = 0;
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
            if (sum > max) {
                max = sum;
            }
            if (sum < 0) {
                sum = 0;
            }
        }
        return max;
    }
}
 
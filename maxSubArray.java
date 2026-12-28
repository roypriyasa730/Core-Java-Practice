public class maxSubArray {
    public int findMaxSubArray(int[] nums) {
        if (nums == null || nums.length == 0) {
            System.err.println("Input array is null or empty");
            return 0;
        }

        int current = nums[0]; // best sum of a subarray that ENDS here
        int best = nums[0]; // best sum seen anywhere

        for (int i = 1; i < nums.length; i++) {
            // either continue the old subarray, or start a new one at nums[i]
            current = Math.max(nums[i], current + nums[i]);
            best = Math.max(best, current);

        }
        return best;
    }
}

class Solution {
    public int longestConsecutive(int[] nums) {
        if (nums.length == 0) {
            return 0;
        }
        Arrays.sort(nums);
        int output = 1;
        int count = 1;
        int prev = nums[0];
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] == prev) {
                continue;
            } else if (nums[i] == (prev+1)) {
                prev = nums[i];
                count++;
            } else {
                output = Math.max(output, count);
                prev = nums[i];
                count = 1;
            }
        }

        return Math.max(output, count);
    }
}

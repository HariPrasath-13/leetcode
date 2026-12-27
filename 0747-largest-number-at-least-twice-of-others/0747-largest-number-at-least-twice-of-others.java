class Solution {
    static int max(int[] nums) {
        int max = 0;
        for (int i = 0; i < nums.length; i++) {
            if (max < nums[i]) {
                max = nums[i];
            }
        }
        return max;
    }

    public int dominantIndex(int[] nums) {
        int max = max(nums);
        int index = 0;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == max) {
                index = i;
            }
            else if (nums[i] * 2 > max) {
                return -1;
            }
        }

        return index;
    }
}
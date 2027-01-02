class Solution {
    public void nextPermutation(int[] nums) {
        int i = nums.length - 2;
        while (i >= 0 && nums[i] >= nums[i + 1]) i--; // find pivot
        if (i >= 0) {
            int j = nums.length - 1;
            while (nums[j] <= nums[i]) j--;            // find successor
            int tmp = nums[i]; nums[i] = nums[j]; nums[j] = tmp;
        }
        for (int l = i + 1, r = nums.length - 1; l < r; l++, r--) { // reverse suffix
            int tmp = nums[l]; nums[l] = nums[r]; nums[r] = tmp;
        }
    }
}

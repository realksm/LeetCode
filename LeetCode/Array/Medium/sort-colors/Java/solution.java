class Solution {
    public void sortColors(int[] nums) {
        int left = -1;
        int right = nums.length;
        int current = 0;

        while(current < right) {
            if(nums[current] == 0) {
                left++;
                nums[left] = nums[left] + nums[current] - (nums[current] = nums[left]);
                current++;
            } else if(nums[current] == 2) {
                right--;
                nums[right] = nums[right] + nums[current] - (nums[current] = nums[right]);
            } else {
                current++;
            }
        }
    }
}

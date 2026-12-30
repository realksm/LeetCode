class Solution {
    public int majorityElement(int[] nums) {
        int count = 0, ans = nums[0];
        for(int num : nums) {
            if(count == 0) ans = num;
            count += num == ans ? 1 : -1;
        }
        return ans;
    }
}

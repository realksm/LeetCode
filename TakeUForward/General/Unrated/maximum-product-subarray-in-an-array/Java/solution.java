class Solution {
    public int maxProduct(int[] nums) {
        int prefix = 1, suffix = 1;
        int max = Integer.MIN_VALUE;
        for(int i = 0; i < nums.length; i++) {
            prefix = prefix == 0 ? 1 : prefix;
            suffix = suffix == 0 ? 1 : suffix;
            prefix *= nums[i];
            suffix *= nums[nums.length - i - 1];
            max = Math.max(max, Math.max(prefix, suffix));
        }
        return max;
    }
}

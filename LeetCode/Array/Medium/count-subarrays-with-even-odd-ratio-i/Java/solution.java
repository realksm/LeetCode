class Solution {
    public int countRatioSubarrays(int[] nums, int a, int b) {
        long ans = 0;

        for(int i = 0; i < nums.length; i++) {
            int y = 0;
            for(int j = i; j < nums.length; j++) {
                y += nums[j] % 2;
                int x = j - i + 1 - y;
                if(y > 0 && (long) x * b <= (long) y * a) ans++;
            }
        }
        return (int) ans;
    }
}

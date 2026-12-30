class Solution {
    public long maxPairStrength(int[] nums) {
        long ans = 0;
        for(int i = 0; i < nums.length; i++) {
            for(int j = i + 1; j < nums.length; j++) {
                long g = gcd(nums[i], nums[j]);
                long x = nums[i] / g;
                long y = nums[j] / g;
                ans = Math.max(ans, x * y);
            }
        }   
        return ans;
    }
    /* 
    f(a, b) = a * b / gcd(a,b)^2
    */

    long gcd(int n, int m) {
        while(m != 0) {
            int t = m;
            m = n % m;
            n = t;
        }
        return n;
    }
}

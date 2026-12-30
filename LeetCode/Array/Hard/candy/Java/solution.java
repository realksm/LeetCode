class Solution {
    public int candy(int[] ratings) {
        int n = ratings.length;
        int ans = 1;
        int up = 0, down = 0, peak = 0;

        for (int i = 1; i < n; i++) {
            if (ratings[i] > ratings[i - 1]) {
                up++;
                peak = up;
                down = 0;
                ans += 1 + up;
            } else if (ratings[i] == ratings[i - 1]) {
                up = down = peak = 0;
                ans += 1;
            } else { 
                up = 0;
                down++;
                ans += 1 + down - (peak >= down ? 1 : 0);
            }
        }
        return ans;
    }
}

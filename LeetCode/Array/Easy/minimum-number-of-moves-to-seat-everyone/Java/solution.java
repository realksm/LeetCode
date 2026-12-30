class Solution {
    public int minMovesToSeat(int[] seats, int[] students) {
        int[] diff = new int[101];

        for(int seat : seats) diff[seat]++;
        for(int student : students) diff[student]--;

        int ans = 0;
        int bal = 0;

        for(int i = 1; i <= 100; i++) {
            bal += diff[i];
            ans += Math.abs(bal);
        }

        return ans;
    }
}

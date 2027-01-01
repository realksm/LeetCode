class Solution {
    public int majorityElement(int[] nums) {
        int count = 0;
        int cand = 0;

        for (int num : nums) {
            if(count == 0) {
                cand = num;
                count = 1;
            } else if(num == cand) {
                count += 1;
            } else {
                count -= 1;
            }
        }

        return cand;
    }
}

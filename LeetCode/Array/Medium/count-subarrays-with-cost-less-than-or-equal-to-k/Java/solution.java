class Solution {
    public long countSubarrays(int[] nums, long k) {
        int n = nums.length;
        Deque<Integer> maxQ = new ArrayDeque<>();
        Deque<Integer> minQ = new ArrayDeque<>();  
        int left = 0;
        long ans = 0;

        for(int right = 0; right < n; right++) {
           
           while(!maxQ.isEmpty() && nums[maxQ.peekLast()] <= nums[right]) { maxQ.pollLast(); }
           while(!minQ.isEmpty() && nums[minQ.peekLast()] >= nums[right]) { minQ.pollLast(); }

           maxQ.offerLast(right);
           minQ.offerLast(right);

           while(left < right &&  (long)(nums[maxQ.peekFirst()] - nums[minQ.peekFirst()]) * (right - left + 1) > k) {
                left++;

                if(!maxQ.isEmpty() && maxQ.peekFirst() < left) { maxQ.pollFirst(); }
                if(!minQ.isEmpty() && minQ.peekFirst() < left) { minQ.pollFirst(); }
           }

            ans += right - left + 1;
        }

        return ans;
    }
}

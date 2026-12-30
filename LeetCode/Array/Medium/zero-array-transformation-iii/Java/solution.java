class Solution {
    public int maxRemoval(int[] nums, int[][] queries) {
        int n = nums.length;
        int[] count = new int[n];
        for (int[] q : queries) count[q[0]]++;
        
        int[][] starts = new int[n][];
        for (int i = 0; i < n; i++) starts[i] = new int[count[i]];
        for (int[] q : queries) starts[q[0]][--count[q[0]]] = q[1];
        
        int[] endCount = new int[n];
        int removed = 0;
        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> b - a);
        
        for (int i = 0; i < n; i++) {
            for (int end : starts[i]) pq.offer(end);
            
            int need = nums[i] - removed;
            if (need > 0) {
                if (need > pq.size()) return -1;
                removed += need;
                while (need-- > 0) {
                    int end = pq.poll();
                    if (end < i) return -1;
                    endCount[end]++;
                }
            }
            removed -= endCount[i];
        }
        return pq.size();
    }
}

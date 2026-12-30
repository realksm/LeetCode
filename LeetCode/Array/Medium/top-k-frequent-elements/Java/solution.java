class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        record T(int num, int freq) {};
        Map<Integer, Integer> count = new HashMap<>();
        for(int num : nums) count.merge(num, 1, Integer::sum);

        Queue<T> minHeap = new PriorityQueue<>(Comparator.comparingInt(T::freq));

        for(Map.Entry<Integer, Integer> entry : count.entrySet()) {
            int num = entry.getKey();
            int freq = entry.getValue();
            minHeap.offer(new T(num, freq));
            if(minHeap.size() > k) minHeap.poll();
        }

        int[] res = new int[k];
        for(int i = 0; i < k; i++) res[i] = minHeap.poll().num; 

        return res;
    }
}

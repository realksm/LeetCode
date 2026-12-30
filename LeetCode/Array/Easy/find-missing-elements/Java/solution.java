class Solution {
    public List<Integer> findMissingElements(int[] nums) {
        BitSet seen = new BitSet(101);
        int min = 100;
        int max = 0;

        for(int num : nums) {
            seen.set(num);
            min = Math.min(min, num);
            max = Math.max(max, num);
        }

        List<Integer> ans = new ArrayList<>();

        for(int i = min + 1; i < max; i++) {
            if(!seen.get(i)) ans.add(i);
        }
        return ans;
    }
}

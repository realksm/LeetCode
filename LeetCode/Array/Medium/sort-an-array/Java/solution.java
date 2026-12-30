class Solution {
    public int[] sortArray(int[] nums) {
        if(nums.length <= 1) return nums;

        int[] left = new int[nums.length / 2];
        int[] right = new int[nums.length - left.length];
        int index = 0;
        for(; index < nums.length; index++) {
            if(index < left.length) {
                left[index] = nums[index];
            } else {
                right[index - left.length] = nums[index];
            }
        }

        sortArray(left);
        sortArray(right);
        return merge(nums, left, right);
    }

    private int[] merge(int[] nums, int[] left, int[] right) {
        int i = 0, j = 0, k = 0;
        while(i < left.length && j < right.length) {
            if(left[i] <= right[j]) {
                nums[k++] = left[i++];
            } else {
                nums[k++] = right[j++];
            }
        }

        while(i < left.length) {
            nums[k++] = left[i++];
        }

        while(j < right.length) {
            nums[k++] = right[j++];
        }

        return nums;
    }
}

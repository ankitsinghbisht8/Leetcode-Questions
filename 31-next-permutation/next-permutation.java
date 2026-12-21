class Solution {
    public void nextPermutation(int[] nums) {
        int n = nums.length;
        int bp = -1;
        for (int i = n - 2; i >= 0; i--) {
            if (nums[i + 1] > nums[i]) {
                bp = i;
                break;
            }
        }
        if (bp == -1) {
            reverse(nums, 0, n - 1);
            return;
        }
        for (int i = n - 1; i > bp; i--) {
            if (nums[i] > nums[bp]) {
                swap(nums, i, bp);
                break;
            }
        }
        reverse(nums, bp + 1, n - 1);
    }

    public void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

    public void reverse(int[] nums, int start, int end) {
        while (start <= end) {
            swap(nums,start,end);
            start++;
            end--;
        }
    }
}
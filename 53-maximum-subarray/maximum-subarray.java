class Solution {
    public int maxSubArray(int[] nums) {
        int currsum = 0;
        int maxsum = Integer.MIN_VALUE;
        for (int n : nums) {
            currsum += n;
            currsum = Math.max(currsum, n);
            maxsum = Math.max(maxsum, currsum);
        }
        return maxsum;
    }
}
class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        int n = nums.length;
        List<List<Integer>> ans = new ArrayList<>();
        if (n < 3) {
            return ans;
        }
        Arrays.sort(nums);
        for (int i = 0; i < n; i++) {
            if(i>0 && nums[i]==nums[i-1]){
                continue;
            }
            int num1 = nums[i];
            int target = -num1;
            getothertwo(nums, target, i + 1, n - 1, ans);
        }
        return ans;
    }

    public void getothertwo(int[] nums, int target, int start, int end, List<List<Integer>> ans) {
        while (start < end) {
            if (nums[start] + nums[end] > target) {
                end--;
            } else if (nums[start] + nums[end] < target) {
                start++;
            } else {
                while (start < end && nums[start] == nums[start + 1]) {
                    start++;
                }
                while (start < end && nums[end] == nums[end - 1]) {
                    end--;
                }
                List<Integer> al = new ArrayList<>();
                // al.add(-target);
                // al.add(nums[start]);
                // al.add(nums[end]);
                // ans.add(al);
                ans.add(Arrays.asList(-target, nums[start], nums[end]));
                start++;
                end--;
            }
        }
    }
}
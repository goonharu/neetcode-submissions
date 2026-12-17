class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> temp = new HashMap<>();
        temp.put(nums[0], 0);
        int[] ans = new int[2];
        for (int i = 1; i < nums.length; i++) {
            int complement = target - nums[i];
            if (temp.containsKey(complement)) {
                if (temp.get(complement) > i) {
                    ans[0] = i;
                    ans[1] = temp.get(complement);
                    return ans;
                }
                ans[0] = temp.get(complement);
                ans[1] = i;
                return ans;
            }
            temp.put(nums[i], i);
        }
        return ans;
    }
}

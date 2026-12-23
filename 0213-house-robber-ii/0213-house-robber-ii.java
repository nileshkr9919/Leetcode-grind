class Solution {
    public int rob(int[] nums) {
        int prev2 = 0, prev1 = 0;
        int n = nums.length;

        if(n == 1) return nums[0];

        for (int i = 0; i < n - 1; i++) {
            int curr = Math.max(prev1, prev2 + nums[i]);
            prev2 = prev1;
            prev1 = curr;
        }

        int a1 = prev1;
        prev2 = 0;
        prev1 = 0;

        for (int i = 1; i < n; i++) {
            int curr = Math.max(prev1, prev2 + nums[i]);
            prev2 = prev1;
            prev1 = curr;
        }

        return Math.max(a1, prev1);
    }
}
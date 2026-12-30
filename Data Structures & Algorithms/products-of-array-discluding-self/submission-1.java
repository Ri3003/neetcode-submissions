class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] ans = new int[n];
        int productNonZero = 1;
        int zeroCount = 0;

        for (int num : nums) {
            if (num == 0) {
                zeroCount++;
            } else {
                productNonZero *= num;
            }
        }

        // If there are 2 or more zeros, every output position stays 0
        if (zeroCount > 1) {
            return ans;
        }

        for (int i = 0; i < n; i++) {
            if (zeroCount == 1) {
                ans[i] = (nums[i] == 0) ? productNonZero : 0;
            } else {
                ans[i] = productNonZero / nums[i];
            }
        }
        return ans;
    }
}

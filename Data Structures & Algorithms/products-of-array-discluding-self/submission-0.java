class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] left = new int[n];
        int[] right = new int[n];
        int[] ans = new int[n];

        int mulL = 1;
        for (int i = 0; i < n; i++) {
            left[i] = mulL;     // product of 0 .. i - 1
            mulL *= nums[i];
        }

        int mulR = 1;
        for (int i = n - 1; i >= 0; i--) {
            right[i] = mulR;    // product of i + 1 .. n - 1
            mulR *= nums[i];
        }

        for (int i = 0; i < n; i++) {
            ans[i] = left[i] * right[i];
        }

        return ans;
    }
}

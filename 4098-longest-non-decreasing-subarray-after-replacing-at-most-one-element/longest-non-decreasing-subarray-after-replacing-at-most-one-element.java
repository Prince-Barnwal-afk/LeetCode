class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        if (n == 0) {
            return 0;
        }

        int prevLen = 0;
        int i = 0;
        int ans = 1;

        while (i < n) {
            int j = i;
            while (j + 1 < n && nums[j] <= nums[j + 1]) {
                j++;
            }

            int len = j - i + 1;
            ans = Math.max(ans, Math.min(len + 1, n));

            if (i > 0 && prevLen > 0) {
                boolean canChangePrev = (i >= 2 && nums[i - 2] <= nums[i]);
                boolean canChangeCurr = (i + 1 < n && nums[i - 1] <= nums[i + 1]);
                if (canChangePrev || canChangeCurr) {
                    ans = Math.max(ans, prevLen + len);
                }
            }

            prevLen = len;
            i = j + 1;
        }

        return ans;
    }
}
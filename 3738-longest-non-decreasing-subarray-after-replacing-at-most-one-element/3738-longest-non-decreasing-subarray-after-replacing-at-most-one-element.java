class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        int ans = 1;
        int prevLen = 0;
        int l = 0;

        while (l < n) {
            int r = l;
            while (r + 1 < n && nums[r] <= nums[r + 1]) {
                r++;
            }

            int len = r - l + 1;
           
            if (len < n) {
                ans = Math.max(ans, len + 1);
            } else {
                ans = Math.max(ans, len);
            }

            if (l > 0) {
                boolean canReplaceLeftBoundary = (prevLen == 1) || (nums[l - 2] <= nums[l]);
                boolean canReplaceRightBoundary = (len == 1) || (nums[l - 1] <= nums[l + 1]);
                if (canReplaceLeftBoundary || canReplaceRightBoundary) {
                    ans = Math.max(ans, prevLen + len);
                }
            }

            prevLen = len;
            l = r + 1;
        }

        return ans;
    }
}
class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;

        if (n <= 2)
            return n;

        int best = 2;
        int p = nums[0] <= nums[1] ? -1 : 0;
        int j = p + 1;

        for (int i = 2; i < n; i++) {
            if (nums[i - 1] > nums[i]) {
                best = Math.max(best, i - p);

                p = (nums[i - 2] <= nums[i] ||
                     (i + 1 < n && nums[i - 1] <= nums[i + 1]))
                    ? j : i - 1;

                j = i;
            }
        }

        return p < 0 ? n : Math.max(best, n - p);
    }
}
class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int sum = 0;
        int ans = Integer.MAX_VALUE;
        int left = 0, right = 0;
        int n = nums.length;

        for(; right < n; right++) {
            // System.out.println(sum);
            sum += nums[right];

            while (sum >= target && left < n) {
                // System.out.println(sum);
                ans = Math.min(right - left + 1, ans);
                sum -= nums[left++];
            }
        }

        return ans == Integer.MAX_VALUE ? 0 : ans;

    }
}
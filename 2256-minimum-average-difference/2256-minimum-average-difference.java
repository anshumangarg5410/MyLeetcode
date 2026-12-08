class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long[] prefixSum = new long[n];
        long[] suffixSum = new long[n];
        long sum = 0;

        prefixSum[0] = nums[0];

        for(int i = 0; i < n; i++) {
            sum += nums[i];
            prefixSum[i] = sum/(i+1);
        }

        suffixSum[n-1] = nums[n-1];

        sum = 0;
        for(int i = n - 1; i >= 0; i--) {
            sum += nums[i];
            suffixSum[i] = sum/(n-i);
        }

        // for(int i : prefixSum) System.out.print(i + " ");
        // System.out.println();
        // for(int i : suffixSum) System.out.print(i + " ");

        long[] minDiff = new long[]{Integer.MAX_VALUE, -1};

        for(int i = 0; i < n; i++) {
            if (i == n - 1) {
                if (prefixSum[i] < minDiff[0]) {
                    minDiff[0] = prefixSum[i];
                    minDiff[1] = i;
                }
                continue;
            }

            if (Math.abs(prefixSum[i] - suffixSum[i + 1]) < minDiff[0]) {
                minDiff[0] = Math.abs(prefixSum[i] - suffixSum[i + 1]);
                minDiff[1] = i;
            }
        }

        return (int)minDiff[1];
    }
}
class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long totalSum = 0;

        for(int num: nums) {
            totalSum += num;
        }

        long prefixSum = 0;
        long minAvgDiff = Long.MAX_VALUE;
        int minIndex = -1;

        for(int i = 0; i < n; i++) {
            prefixSum += nums[i];
            long avg1 = prefixSum / (i + 1);
            long avg2 = (i == n - 1) ? 0 : (totalSum - prefixSum) / (n - i - 1);

            long diff = Math.abs(avg1 - avg2);

            if (diff < minAvgDiff) {
                minAvgDiff = diff;
                minIndex = i;
            }
        }

        return minIndex;
    }
}
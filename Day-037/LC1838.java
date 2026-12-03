class Solution {
    public boolean isPossible(int nums[], int k, int len) {
        long windSum = 0;
        for(int i = 0; i < len; i++) {
            windSum += nums[i];
        }

        if((long) nums[len - 1] * len - windSum <= k) {
            return true;
        }

        int i = 0;
        int j = len;

        while(j < nums.length) {
            windSum -= nums[i];
            i++;
            windSum += nums[j];

            if((long) nums[len - 1 + i] * len - windSum <= k) {
                return true;
            }
            j++;
        }

        return false;
    }
    public int maxFrequency(int[] nums, int k) {
        Arrays.sort(nums);

        int low = 1;
        int high = nums.length;
        int result = 0;

        while(low <= high) {
            int mid = low + (high - low) / 2;

            if(isPossible(nums, k, mid)) {
                result = mid;
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return result;
    }
}
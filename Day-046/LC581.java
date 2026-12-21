class Solution {
    public int findUnsortedSubarray(int[] nums) {
        int n = nums.length;

        if(n == 1) return 0;

        int min = -1;

        for(int i = 0; i < n - 1; i++) {
            if(nums[i] > nums[i + 1]) {
                min = i;
                break;
            }
        }

        if(min == -1) return 0;

        int max = 0;

        for(int i = n - 1; i > 0; i--) {
            if(nums[i] < nums[i - 1]) {
                max = i;
                break;
            }
        }

        int subMin = Integer.MAX_VALUE;
        int subMax = Integer.MIN_VALUE;

        for (int i = min; i <= max; i++) {
            subMin = Math.min(subMin, nums[i]);
            subMax = Math.max(subMax, nums[i]);
        }

        while (min > 0 && nums[min - 1] > subMin) {
            min--;
        }

        while (max < n - 1 && nums[max + 1] < subMax) {
            max++;
        }

        return max - min + 1;
    }
}
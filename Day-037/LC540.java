class Solution {
    public int singleNonDuplicate(int[] nums) {
        if(nums.length == 1) {
            return nums[0];
        }
        int i = 0;
        int j = nums.length - 1;
        int ans = 0;

        while(i <= j) {
            int mid = i + (j - i) / 2;

            if(mid == 0 && nums[mid + 1] != nums[mid]) {
                ans = nums[mid];
                break;
            }

            if(mid == nums.length - 1 && nums[mid - 1] != nums[mid]) {
                ans = nums[mid];
                break;
            }

            if(nums[mid + 1] != nums[mid] && nums[mid - 1] != nums[mid]) {
                ans = nums[mid];
                break;
            }

            if(nums[mid + 1] != nums[mid]) {
                if(mid % 2 == 0) {
                    j = mid - 1;
                } else {
                    i = mid + 1;
                }
            } else {
                if(mid % 2 != 0) {
                    j = mid - 1;
                } else {
                    i = mid + 1;
                }
            }
        }

        return ans;
    }
}
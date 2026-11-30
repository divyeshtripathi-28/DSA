class Solution {
    public int bSearch(int[] nums, int target, int i, int j) {
        if(i > j) {
            return -1;
        }

        int mid = i + (j - i) / 2;

        if(nums[mid] == target) {
            return mid;
        }
        if(nums[i] <= nums[mid]) {
            if(nums[i] <= target && nums[mid] > target) {
                return bSearch(nums, target, i, mid - 1);
            } else {
                return bSearch(nums, target, mid + 1, j);
            }
        } else {
            if(nums[j] >= target && nums[mid + 1] <= target) {
                return bSearch(nums, target, mid + 1, j);
            } else {
                return bSearch(nums, target, i, mid - 1);
            }
        }
    }
    public int search(int[] nums, int target) {
        return bSearch(nums, target, 0, nums.length - 1);
    }
}
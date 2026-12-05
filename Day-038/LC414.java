class Solution {
    public int thirdMax(int[] nums) {
        Arrays.sort(nums);
        int maxNum = 1;
        int thirdMax = nums[nums.length - 1];

        for(int i = nums.length - 2; i >= 0; i--) {
            if(nums[i] != thirdMax) {
                maxNum++;
                thirdMax = nums[i];
            }

            if(maxNum == 3) {
                break;
            }
        }

        if(maxNum == 3) {
            return thirdMax;
        } else {
            return nums[nums.length - 1];
        }
    }
}
class Solution {
    public int majorityElement(int[] nums) {
        Arrays.sort(nums);
        int maxnum = nums[nums.length/2];
        return maxnum;
    }
}
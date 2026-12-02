class Solution {
    public int singleNumber(int[] nums) {
        Arrays.sort(nums);
        for(int i=0; i<nums.length-1; i++){
            if(i%2 == 0){
                if(nums[i] != nums[i+1]){
                    return nums[i];
                }
            }
        }
        if(nums.length > 1)
        {if(nums[nums.length-1] != nums[nums.length-2]){
            return nums[nums.length-1];
        }}
        if(nums.length == 1){
            return nums[0];
        }
        return -1;
    }
}
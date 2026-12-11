class Solution {
    public int[] rearrangeArray(int[] nums) {
        int arr[] = new int[nums.length];

        int i = 0;
        int j = 0;

        for(i = 0; i < nums.length; i++) {
            if(nums[i] > 0) {
                break;
            }
        }

        for(j = 0; j < nums.length; j++) {
            if(nums[j] < 0) {
                break;
            }
        }

        for(int k = 0; k < arr.length; k++) {
            if(k % 2 == 0) {
                arr[k] = nums[i];
                i++;
                while(i < nums.length && nums[i] < 0) {
                    i++;
                }
            } else {
                arr[k] = nums[j];
                j++;
                while(j < nums.length && nums[j] > 0) {
                    j++;
                }
            }
        }

        return arr;
    }
}
class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set = new HashSet<>();

        for(int i = 0; i < nums.length; i++) {
            set.add(nums[i]);
        }

        int maxLen = 0;

        for(int num : set) {
            if(!set.contains(num - 1)) {
                int len = 1;

                for(int j = num + 1; set.contains(j); j++) {
                    len++;
                }

                maxLen = Math.max(len, maxLen);
            }
        }

        return maxLen;
    }
}
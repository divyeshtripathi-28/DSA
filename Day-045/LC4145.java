class Solution {
    public int countSubarrays(int[] nums) {
        Map<Integer, Integer> map = new HashMap<>();

        for(int i = 0; i < nums.length; i++) {
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }

        int count = 0;

        Set<Integer> keys = map.keySet();

        for(int key: keys) {
            count += map.get(key) - 1;
        }

        return count;
    }
}
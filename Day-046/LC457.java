class Solution {
    public boolean circularArrayLoop(int[] nums) {
        int n = nums.length;
        if(n== 1) return false;
        for(int i = 0; i < n; i++) {
            int j = i;
            boolean isForward = nums[i] > 0;
            HashSet<Integer> set = new HashSet<>();
            set.add(j);

            while(true) {
                if ((nums[j] > 0) != isForward) break;

                int nextJ = ((j + nums[j]) % n + n) % n;

                if (nextJ == j) break;

                if (set.contains(nextJ)) return true;
                
                j = nextJ;
                set.add(j);
            }
        }

        return false;
    }
}
class Solution {
    public int numberOfBeams(String[] bank) {
        int start = -1;
        int n = bank.length;
        int m = bank[0].length();

        for(int i = 0; i < n; i++) {
            int curr = 0;
            for(int j = 0; j < m; j++) {
                if(bank[i].charAt(j) == '1') curr++;
            }

            if(curr > 0) {
                start = i;
                break;
            }
        }

        if(start == -1) return 0;

        int prev = 0;
        int ans = 0;

        for(int i = start; i < n; i++) {
            int curr = 0;
            for(int j = 0; j < m; j++) {
                if(bank[i].charAt(j) == '1') curr++;
            }

            if(curr == 0) continue;

            ans += prev * curr;
            prev = curr;
        }

        return ans;
    }
}
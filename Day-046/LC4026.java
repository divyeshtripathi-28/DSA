class Solution {
    public int maximumGap(String skill, String station) {
        int n = skill.length();
        int m = station.length();

        int left[] = new int[n];
        int right[] = new int[n];

        int j = 0;

        for(int i = 0; i < m; i++) {
            if(station.charAt(i) == skill.charAt(j)) {
                left[j] = i;
                j++;
            }
            if(j == n) break;
        }

        j = n - 1;

        for(int i = m - 1; i >= 0; i--) {
            if(station.charAt(i) == skill.charAt(j)) {
                right[j] = i;
                j--;
            }

            if(j == -1) break;
        }

        int max = Integer.MIN_VALUE;

        for(int i = 0; i < n - 1; i++) {
            max = Math.max(max, right[i + 1] - left[i]);
        }

        if(max < 0) return 0;

        return max;
    }
}
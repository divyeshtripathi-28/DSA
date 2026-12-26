class Solution {
    public long maximumSubsequenceCount(String text, String pattern) {
        long ans = 0;
        int pratham = 0;
        int duitiya = 0;
        int n = text.length();

        for(int i = 0; i < n; i++) {
            if(text.charAt(i) == pattern.charAt(0)) pratham++;
            if(text.charAt(i) == pattern.charAt(1)) duitiya++;
        }

        if(pratham <= duitiya) {
            int first = 1;

            for(int i = 0; i < n; i++) {
                if(text.charAt(i) == pattern.charAt(1)) ans += first;
                if(text.charAt(i) == pattern.charAt(0)) first++;
            }
        } else {
            int first = 0;

            for(int i = 0; i < n; i++) {
                if(text.charAt(i) == pattern.charAt(1)) ans += first;
                if(text.charAt(i) == pattern.charAt(0)) first++;
            }

            ans += first;
        }

        return ans;
        
    }
}
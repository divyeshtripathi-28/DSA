class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int i = 0;
        int j = 0;
        int n = s.length();

        while(i < n && j < words.length) {
            if(n - i < words[j].length()) return false;

            for(int k = 0; k < words[j].length(); k++) {
                if(s.charAt(i) != words[j].charAt(k)) return false;
                i++;
            }

            j++;
        }

        if(i < n) {
            return false;
        }
        return true;
    }
}
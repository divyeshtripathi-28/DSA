class Solution {
    public int numberOfSpecialChars(String word) {
        boolean freq[] = new boolean[26];

        for(int i = 0; i < word.length(); i++) {
            char ch = word.charAt(i);

            if(ch >= 'a' && ch <= 'z') {
                freq[ch - 'a'] = true;
            }
        }

        int special = 0;

        for(int i = 0; i < word.length(); i++) {
            char ch = word.charAt(i);

            if(ch >= 'A' && ch <= 'Z' && freq[ch - 'A']) {
                freq[ch - 'A'] = false;
                special++;
            }
        }

        return special;
    }
}
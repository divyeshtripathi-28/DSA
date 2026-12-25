class Solution {
    public int longestPalindrome(String s) {
        HashMap<Character, Integer> map = new HashMap<>();

        for(int i = 0; i < s.length(); i++) {
            map.put(s.charAt(i), map.getOrDefault(s.charAt(i), 0) + 1);
        }

        Set<Character> keys = map.keySet();
        int len = 0;
        boolean first = true;

        for(char key: keys) {
            int val = map.get(key);

            if(val % 2 == 0) {
                len += val;
            } else {
                if(first) {
                    first = false;
                    len++;
                }
                len += val - 1;
            }
        }

        return len;
    }
}
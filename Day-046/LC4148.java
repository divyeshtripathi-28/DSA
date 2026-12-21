class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        HashMap<Character, Integer> map = new HashMap<>();

        for(int i = 0; i < word.length(); i++) {
            map.put(word.charAt(i), map.getOrDefault(word.charAt(i), 0) + 1);
        }

        int score = 0;

        for(int i = 0; i < chars.length(); i++) {
            int freq = map.getOrDefault(chars.charAt(i), 0);

            if(limits[i] - freq >= 0) {
                score += freq;
            } else {
                score += limits[i];
            }
        }

        return score;
    }
}
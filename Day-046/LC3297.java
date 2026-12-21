class Solution {
    public long validSubstringCount(String word1, String word2) {
        int n = word1.length();
        int m = word2.length();
        if(m > n) return 0L;

        HashMap<Character, Integer> map = new HashMap<>();
        HashSet<Character> set = new HashSet<>();

        int i = 0;
        int j = 0;

        for(j = 0; j < m; j++) {
            map.put(word2.charAt(j), map.getOrDefault(word2.charAt(j), 0) + 1);
            set.add(word2.charAt(j));
        }

        j = 0;
        long count = 0;
        int req = m;

        while(j < n) {
            char ch = word1.charAt(j);

            if(map.containsKey(ch)) {
                if(map.get(ch) > 0) req--;
                map.put(ch, map.get(ch) - 1);
            }

            while(req == 0) {
                count += n - j;

                if(set.contains(word1.charAt(i))) {
                    map.put(word1.charAt(i), map.get(word1.charAt(i)) + 1);
                    if(map.get(word1.charAt(i)) > 0) req++;
                }

                i++;
            }

            j++;
        }

        return count;
    }
}
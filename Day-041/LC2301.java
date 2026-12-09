class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        Map<Character, Set<Character>> map = new HashMap<>();

        for (char[] m : mappings) {
            map.computeIfAbsent(m[1], k -> new HashSet<>())
                .add(m[0]);
        }

        int n = s.length();
        int m = sub.length();

        for(int i = 0; i <= n - m; i++) {
            boolean matched = true;

            for (int j = 0; j < m; j++) {
                char original = sub. charAt (j);
                char current = s.charAt(i + j);

                if(original == current) {
                    continue;
                }

                if(!map.containsKey(current) || !map.get(current).contains(original)) {
                    matched = false;
                    break;
                }
            }

            if(matched) {
                return true;
            }
        }

        return false;
    }
}
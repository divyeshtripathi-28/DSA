class Solution {
    public long findPermutationDifference(String s, String t) {
        long minDiff = 0;
        int n = t.length();

        Map<Character, PriorityQueue<Integer>> map = new HashMap<>();

        for(int i = 0; i < n; i++) {
            map.putIfAbsent(t.charAt(i), new PriorityQueue<>());
            
            PriorityQueue<Integer> pq = map.get(t.charAt(i));
            pq.add(i);
        }

        for(int i = 0; i < n; i++) {
            PriorityQueue<Integer> pq = map.get(s.charAt(i));
            int idx = pq.remove();

            minDiff += (long) Math.abs(i - idx);
        }

        return minDiff;
    }
}
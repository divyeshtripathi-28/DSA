class AllOne {
    HashMap<String, Integer> map;
    HashMap<Integer, HashSet<String>> freq;
    int minFreq;
    int maxFreq;

    public AllOne() {
        map = new HashMap<>();
        freq = new HashMap<>();
        minFreq = 0;
        maxFreq = 0;
    }
    
    public void inc(String key) {
        if(!map.containsKey(key)) {
            map.put(key, 1);
            minFreq = 1;
            if(maxFreq < 1) {
                maxFreq = 1;
            }

            HashSet<String> set = freq.getOrDefault(map.get(key), new HashSet<>());
            set.add(key);
            freq.put(map.get(key), set);
        } else {
            HashSet<String> set = freq.get(map.get(key));
            set.remove(key);

            if(set.isEmpty()) {
                freq.remove(map.get(key));
                if(map.get(key) == minFreq) {
                    minFreq++;
                }
            }

            map.put(key, map.get(key) + 1);

            if(maxFreq < map.get(key)) {
                maxFreq = map.get(key);
            }

            HashSet<String> set2 = freq.getOrDefault(map.get(key), new HashSet<>());
            set2.add(key);
            freq.put(map.get(key), set2);
        }
    }
    
    public void dec(String key) {
        int count = map.get(key);
        HashSet<String> set = freq.get(count);
        set.remove(key);

        if(set.isEmpty()) {
            freq.remove(count);
        }

        if(count == 1) {
            map.remove(key);

            if(map.isEmpty()) {
                minFreq = 0;
                maxFreq = 0;
            } else if(!freq.containsKey(1)) {
                while (!freq.containsKey(minFreq)) {
                    minFreq++;
                }
            }

        } else {
            map.put(key, count - 1);

            freq.computeIfAbsent(count - 1, k -> new HashSet<>()).add(key);

            if(count - 1 < minFreq) {
                minFreq = count - 1;
            }

            if(count == maxFreq && !freq.containsKey(count)) {
                maxFreq--;
            }
        }
    }
    
    public String getMaxKey() {
        if (map.isEmpty()) return "";
        return freq.get(maxFreq).iterator().next();
    }
    
    public String getMinKey() {
        if (map.isEmpty()) return "";
        return freq.get(minFreq).iterator().next();
    }
}

/**
 * Your AllOne object will be instantiated and called as such:
 * AllOne obj = new AllOne();
 * obj.inc(key);
 * obj.dec(key);
 * String param_3 = obj.getMaxKey();
 * String param_4 = obj.getMinKey();
 */
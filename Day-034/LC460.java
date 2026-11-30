class LFUCache {
    HashMap<Integer,Integer> map;
    HashMap<Integer, Integer> freq;
    HashMap<Integer, LinkedHashSet<Integer>> freqSet;
    int cap;
    int minFreq;

    public LFUCache(int capacity) {
        cap = capacity;
        map = new HashMap<>();
        freq = new HashMap<>();
        freqSet = new HashMap<>();
        minFreq = 1;
    }
    
    public int get(int key) {
        if(!map.containsKey(key)) {
            return -1;
        }

        LinkedHashSet<Integer> set = freqSet.get(freq.get(key));
        set.remove(key);

        if(set.isEmpty() && freq.get(key) == minFreq) {
            freqSet.remove(freq.get(key));
            minFreq++;
        }

        freq.put(key, freq.get(key) + 1);

        set = freqSet.getOrDefault(freq.get(key), new LinkedHashSet<>());

        set.add(key);
        freqSet.put(freq.get(key), set);

        return map.get(key);
    }
    
    public void put(int key, int value) {
        if(!map.containsKey(key) && map.size() > cap - 1) {
            LinkedHashSet<Integer> set = freqSet.get(minFreq);
            int first = set.iterator().next();

            set.remove(first);

            if(set.isEmpty()) {
                freqSet.remove(minFreq);
                minFreq++;
            }

            map.remove(first);
            freq.remove(first);
        }

        if(!map.containsKey(key)) {
            freq.put(key, 1);
            LinkedHashSet<Integer> set = freqSet.getOrDefault(freq.get(key), new LinkedHashSet<>());
            set.add(key);
            freqSet.put(freq.get(key), set);
            minFreq = 1;
        } else {
            LinkedHashSet<Integer> set = freqSet.get(freq.get(key));
            set.remove(key);

            if(set.isEmpty() && freq.get(key) == minFreq) {
                freqSet.remove(freq.get(key));
                minFreq++;
            }

            freq.put(key, freq.get(key) + 1);

            set = freqSet.getOrDefault(freq.get(key), new LinkedHashSet<>());

            set.add(key);
            freqSet.put(freq.get(key), set);
        }
        map.put(key, value);
    }
}

/**
 * Your LFUCache object will be instantiated and called as such:
 * LFUCache obj = new LFUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */
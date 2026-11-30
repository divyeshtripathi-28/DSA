class AuthenticationManager {
    HashMap<String, Integer> map;
    int t2l;

    public AuthenticationManager(int timeToLive) {
        map = new HashMap<>();
        t2l = timeToLive;
    }
    
    public void generate(String tokenId, int currentTime) {
        map.put(tokenId, currentTime);
    }
    
    public void renew(String tokenId, int currentTime) {
        if(!map.containsKey(tokenId)) return;
        if(currentTime - map.get(tokenId) >= t2l) {
            map.remove(tokenId);
        } else {
            map.put(tokenId, currentTime);
        }
    }
    
    public int countUnexpiredTokens(int currentTime) {
        Set<String> keys = map.keySet();

        map.values().removeIf(generateTime -> currentTime - generateTime >= t2l);

        return map.size();
    }
}

/**
 * Your AuthenticationManager object will be instantiated and called as such:
 * AuthenticationManager obj = new AuthenticationManager(timeToLive);
 * obj.generate(tokenId,currentTime);
 * obj.renew(tokenId,currentTime);
 * int param_3 = obj.countUnexpiredTokens(currentTime);
 */
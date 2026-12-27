class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {
        int time = 0;
        while(time < t && x < 100) {
            if(x < 70) {
                time += fastRate;
            } else {
                time += slowRate;
            }
            x++;
        }

        if(time > t) x--;

        return x;
    }
}
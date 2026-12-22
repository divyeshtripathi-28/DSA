class Solution {
    public int minDeletion(String s, int k) {
        int arr[] = new int[26];
        int dist = 0;

        for(int i = 0; i < s.length(); i++) {
            if(arr[s.charAt(i) - 'a'] == 0) dist++;
            arr[s.charAt(i) - 'a']++;
        }

        if(dist <= k) return 0;

        Arrays.sort(arr);

        int i=0;

        while(arr[i] == 0) {
            i++;
        }

        int min = 0;

        int req = dist - k;

        while(req > 0) {
            min += arr[i++];
            req--;
        }

        return min;
    }
}
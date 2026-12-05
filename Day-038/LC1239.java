class Solution {
    public void maxL(List<String> arr, int max[], int i, int currMax, boolean incl[]) {
        for(int j = 0; j < arr.get(i).length(); j++) {
            char ch = arr.get(i).charAt(j);

            if(incl[ch - 'a']) {
                for(int k = 0; k < j; k++) {
                    incl[arr.get(i).charAt(k) - 'a'] = false;
                }
                return;
            } else {
                incl[ch - 'a'] = true;
            }
        }

        currMax += arr.get(i).length();

        for(int j = i + 1; j < arr.size(); j++) {
            maxL(arr, max, j, currMax, incl);
        }

        max[0] = Math.max(currMax, max[0]);

        for(int j = 0; j < arr.get(i).length(); j++) {
            char ch = arr.get(i).charAt(j);

            incl[ch - 'a'] = false;
        }
    }
    public int maxLength(List<String> arr) {
        boolean incl[] = new boolean[26];

        int max[] = {0};

        for(int i = 0; i < arr.size(); i++) {
            maxL(arr, max, i, 0, incl);
        }

        return max[0];
    }
}
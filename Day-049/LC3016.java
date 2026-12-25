class Solution {
    public int minimumPushes(String word) {
        int letters[] = new int[26];

        for(int i = 0; i < word.length(); i++) {
            letters[word.charAt(i) - 'a']++;
        }

        Arrays.sort(letters);

        for (int i = 0, j = letters.length - 1; i < j; i++, j--) {
            int temp = letters[i];
            letters[i] = letters[j];
            letters[j] = temp;
        }

        int minPush = 0;

        for(int i = 0; i < 26; i++) {
            if(letters[i] == 0) break;
            if(i < 8) {
                minPush += letters[i];
            } else if(i < 16) {
                minPush += 2 * letters[i];
            } else if(i < 24) {
                minPush += 3 * letters[i];
            } else {
                minPush += 4 * letters[i];
            }
        }

        return minPush;
    }
}
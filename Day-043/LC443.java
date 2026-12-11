class Solution {
    public int compress(char[] chars) {
        int i = 0, j = 0;
        int count = 0;
        StringBuilder sb = new StringBuilder();

        while(j < chars.length) {
            if(chars[i] == chars[j]) {
                count++;
                j++;
            } else {
                sb.append(chars[i]);
                if(count > 1) {
                    sb.append(count);
                }
                count = 0;
                i = j;
            }
        }

        sb.append(chars[i]);
        if(count > 1) {
            sb.append(count);
        }

        for(int k = 0; k < sb.length(); k++) {
            chars[k] = sb.charAt(k);
        }

        return sb.length();
    }
}
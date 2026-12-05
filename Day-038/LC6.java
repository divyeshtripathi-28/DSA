class Solution {
    public String convert(String s, int numRows) {
        if(numRows == 1) {
            return s;
        }
        StringBuilder[] arr = new StringBuilder[numRows];

        for(int i = 0; i < numRows; i++) {
            arr[i] = new StringBuilder();
        }

        int j = 0;
        boolean rev = false;

        for(int i = 0; i < s.length(); i++) {
            arr[j].append(s.charAt(i));

            if(j == 0 && rev == true) {
                rev = false;
            }

            if(j == numRows - 1 && rev == false) {
                rev = true;
            }

            if(rev) {
                j--;
            } else {
                j++;
            }
        }

        StringBuilder sb = new StringBuilder();

        for(int i = 0; i < numRows; i++) {
            sb.append(arr[i]);
        }

        return sb.toString();
    }
}
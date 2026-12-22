class Solution {
    public int maximum69Number (int num) {
        boolean first = true;

        StringBuilder sb = new StringBuilder();

        sb.append(num);

        for(int i = 0; i < sb.length(); i++) {
            if(first && sb.charAt(i) == '6') {
                first = false;
                sb.setCharAt(i, '9');
            }
        }

        String s = sb.toString();

        return Integer.parseInt(s);
    }
}
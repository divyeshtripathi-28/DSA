class Solution {
    public void backtrack(int n, List<String> list, StringBuilder sb) {
        if(sb.length() == n) {
            String s = sb.toString();
            list.add(s);
            return;
        }

        int len = sb.length();

        char lastChar = len == 0 ? '1' : sb.charAt(len - 1);

        sb.append('1');
        backtrack(n, list, sb);
        sb.setLength(len);

        if(lastChar == '1') {
            sb.append('0');
            backtrack(n, list, sb);
            sb.setLength(len);
        }
    }
    public List<String> validStrings(int n) {
        List<String> list = new ArrayList<>();

        backtrack(n, list, new StringBuilder());

        return list;
    }
}
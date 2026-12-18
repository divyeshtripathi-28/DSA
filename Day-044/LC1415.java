class Solution {
    public void createHappyString(int n, StringBuilder sb, List<String> list) {
        if(sb.length() == n) {
            String s = sb.toString();
            list.add(s);
            return;
        }

        int length = sb.length();

        char lastChar = length == 0 ? 'd' : sb.charAt(length - 1);

        if(lastChar != 'a') {
            sb.append('a');
            createHappyString(n, sb, list);
            sb.setLength(length);
        }

        if(lastChar != 'b') {
            sb.append('b');
            createHappyString(n, sb, list);
            sb.setLength(length);
        }

        if(lastChar != 'c') {
            sb.append('c');
            createHappyString(n, sb, list);
            sb.setLength(length);
        }
    }
    public String getHappyString(int n, int k) {
        List<String> list = new ArrayList<>();

        createHappyString(n, new StringBuilder(), list);

        if(list.size() < k) return "";

        return list.get(k - 1);
    }
}
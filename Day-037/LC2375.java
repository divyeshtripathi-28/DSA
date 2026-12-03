class Solution {
    public void allPossible(List<String> list, boolean[] done, StringBuilder sb, int len) {
        if(sb.length() == len) {
            StringBuilder sb2 = new StringBuilder(sb);
            list.add(sb2.toString());
            return;
        }

        int length = sb.length();

        for(int i = 1; i <= len; i++) {
            if(!done[i]) {
                done[i] = true;
                sb.append(i);
                allPossible(list, done, sb, len);
                done[i] = false;
                sb.setLength(length);
            }
        }
    }
    public String smallestNumber(String pattern) {
        List<String> list = new ArrayList<>();

        allPossible(list, new boolean[pattern.length() + 2], new StringBuilder(), pattern.length() + 1);
        String result = list.get(0);

        for(String s: list) {
            boolean isRight = true;

            for(int i = 0; i < s.length() - 1; i++) {
                if(pattern.charAt(i) == 'I' && s.charAt(i) > s.charAt(i + 1)) {
                    isRight = false;
                    break;
                }

                if(pattern.charAt(i) == 'D' && s.charAt(i) < s.charAt(i + 1)) {
                    isRight = false;
                    break;
                }
            }

            if(isRight) {
                result = s;
                break;
            }
        }

        return result;
    }
}
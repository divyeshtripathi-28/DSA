class Solution {
    public void backtrack(int n, int k, List<Integer> list, StringBuilder sb) {
        if(sb.length() == n) {
            String s = sb.toString();

            list.add(Integer.parseInt(s));

            return;
        }

        int length = sb.length();

        for(int i = 0; i <= 9; i++) {
            if(length == 0 && i == 0) {
                continue;
            }

            if(length == 0) {
                sb.append(i);
                backtrack(n, k, list, sb);
                sb.setLength(length);
            } else {
                char ch = sb.charAt(length - 1);

                if(Math.abs(i - (ch - '0')) == k) {
                    sb.append(i);
                    backtrack(n, k, list, sb);
                    sb.setLength(length);
                }
            }
        }
    }
    public int[] numsSameConsecDiff(int n, int k) {
        List<Integer> list = new ArrayList<>();

        backtrack(n, k, list, new StringBuilder());

        int result[] = new int[list.size()];

        for(int i = 0; i < result.length; i++) {
            result[i] = list.get(i);
        }

        return result;
    }
}
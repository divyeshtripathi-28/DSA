class Solution {
    public String removeKdigits(String num, int k) {
        StringBuilder result = new StringBuilder();

        char st[] = new char[num.length() + 1];
        int top = -1;

        st[++top] = num.charAt(0);
        int i = 1;

        while(i < num.length() && k > 0) {
            if(num.charAt(i) >= st[top]) {
                st[++top] = num.charAt(i);
            } else {
                while(top != -1 && st[top] > num.charAt(i) && k > 0) {
                    top--;
                    k--;
                }
                st[++top] = num.charAt(i);
            }
            i++;
        }

        while(i < num.length()) {
            st[++top] = num.charAt(i);
            i++;
        }

        while(top != -1) {
            if(k == 0) {
                result.append(st[top--]);
            } else {
                top--;
                k--;
            }
            
        }

        Queue<Character> q = new LinkedList<>();

        String s = result.reverse().toString();

        for(int j = 0; j < s.length(); j++) {
            q.add(s.charAt(j));
        }

        while(!q.isEmpty() && q.peek() == '0') {
            q.remove();
        }

        String resultantString = "";

        while(!q.isEmpty()) {
            resultantString += q.remove();
        }

        if(resultantString == "") {
            return "0";
        }

        return resultantString;
    }
}
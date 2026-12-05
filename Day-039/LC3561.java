class Solution {
    public String resultingString(String s) {
        char st[] = new char[s.length()];
        int top = -1;

        for(int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if(top == -1) {
                st[++top] = ch;
            } else {
                if(ch - st[top] == 1 || st[top] - ch == 1 || (ch == 'a' && st[top] == 'z') || (st[top] == 'a' && ch == 'z')) {
                    top--;
                } else {
                    st[++top] = ch;
                }
            }
        }

        StringBuilder sb = new StringBuilder();

        while(top != -1) {
            sb.insert(0, st[top--]);
        }

        return sb.toString();
    }
}
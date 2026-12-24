class Solution {
    public String addStrings(String num1, String num2) {
        StringBuilder sb = new StringBuilder();

        int n = num1.length();
        int m = num2.length();

        int i = n - 1;
        int j = m - 1;

        int carry = 0;

        while(i >= 0 && j >= 0) {
            int ch1 = num1.charAt(i) - '0';
            int ch2 = num2.charAt(j) - '0';

            int sum = ch1 + ch2 + carry;

            sb.insert(0, sum % 10);

            carry = sum / 10;
            i--;
            j--;
        }

        while(i >= 0) {
            int ch1 = num1.charAt(i) - '0';
            int sum = ch1 + carry;

            sb.insert(0, sum % 10);

            carry = sum / 10;
            i--;
        }

        while(j >= 0) {
            int ch2 = num2.charAt(j) - '0';
            int sum = ch2 + carry;

            sb.insert(0, sum % 10);

            carry = sum / 10;
            j--;
        }

        if(carry > 0) sb.insert(0, carry);

        return sb.toString();
    }
}
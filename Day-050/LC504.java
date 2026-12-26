class Solution {
    public String convertToBase7(int num) {
        boolean isNegative = false;
        if(num < 0) isNegative = true;

        if(num == 0) {
            return "0";
        }

        num = Math.abs(num);
        StringBuilder sb = new StringBuilder();

        while(num != 0) {
            int rem = num % 7;
            sb.insert(0, rem);
            num = num / 7;
        }

        if(isNegative) sb.insert(0, '-');

        return sb.toString();
    }
}
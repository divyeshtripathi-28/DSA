class Solution {
    public int arrangeCoins(int n) {
        long i = 1;
        long j = n;
        long result = 1;

        while(i <= j) {
            long mid = i + (j - i) / 2;

            if((mid * (mid + 1)) / 2 <= n) {
                result = mid;
                i = mid + 1;
            } else {
                j = mid - 1;
            }
        }

        return (int) result;
    }
}
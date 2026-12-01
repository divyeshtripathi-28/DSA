class Solution {
    long ab, bc, ac, abc;
    public long gcd(long a, long b) {
        return b == 0 ? a : gcd(b, a % b);
    }

    public long lcm(long a, long b) {
        if (a == 0 || b == 0) return 0;
        long g = gcd(a, b);

        if (a / g > 2000000000L / b) {
            return 2000000001L;
        }
        return (a / g) * b;
    }

    public long countUgly(int n, int a, int b, int c) {
        return (long) n/a + n/b + n/c - n/ab - n/bc - n/ac + n/abc;
    }

    public int nthUglyNumber(int n, int a, int b, int c) {
        ab = lcm(a, b);
        bc = lcm(b, c);
        ac = lcm(a, c);
        abc = lcm(ab, c);

        int i = 1;
        int j = 2000000000;
        long result = 2000000000;

        while(i <= j) {
            int mid = i + (j - i) / 2;

            if(countUgly(mid, a, b, c) >= n) {
                result = mid;
                j = mid - 1;
            } else {
                i = mid + 1;
            }
        }

        return (int)result;
    }
}
class Solution {
    public void backtrack(int n, int k, List<Integer> divs, int result[], int curr[], int i, long mul, int divIdx) {
        if(i == k) return;
        if(i == k - 1) {
            if(curr[i - 1] > n / mul) return;

            curr[i] = (int) (n / mul);

            if(curr[i] - curr[0] < result[i] - result[0]) {
                System.arraycopy(curr, 0, result, 0, k);
            }
            return;
        }


        for(int start = divIdx; start < divs.size(); start++) {
            int d = divs.get(start);
            if ((n / mul) % d != 0) continue;
            if (mul * Math.pow(d, k - i) > n) break;
            curr[i] = d;
            backtrack(n, k, divs, result, curr, i + 1, mul * d, start);
        }
    }
    public int[] minDifference(int n, int k) {
        List<Integer> divs = new ArrayList<>();
        divs.add(1);

        for(int i = 2; i * i <= n; i++) {
            if(n % i == 0) {
                divs.add(i);

                if(n / i != i) {
                    divs.add(n / i);
                }
            }
        }

        Collections.sort(divs);

        divs.add(n);

        int result[] = new int[k];

        for(int i = 0; i < k - 1; i++) {
            result[i] = 1;
        }

        result[k - 1] = n;

        backtrack(n, k, divs, result, new int[k], 0, 1L, 0);

        return result;
    }
}
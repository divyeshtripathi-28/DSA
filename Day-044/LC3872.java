class Solution {
    public int longestArithmetic(int[] a) {
        int len = a.length, res = 3;
        int[] l = new int[len], r = new int[len];
        for (int i = 0; i < len; i++) {
            l[i] = (i > 1 && a[i] - a[i - 1] == a[i - 1] - a[i - 2]) ? l[i - 1] + 1 : (i == 0 ? 1 : 2);
            res = Math.max(res, l[i]);
        }
        for (int i = len - 1; i >= 0; i--) {
            r[i] = (i < len - 2 && a[i + 1] - a[i] == a[i + 2] - a[i + 1]) ? r[i + 1] + 1 : (i == len - 1 ? 1 : 2);
        }
        for (int i = 0; i < len; i++) {
            if (i > 0) res = Math.max(res, l[i - 1] + 1);
            if (i + 1 < len) res = Math.max(res, r[i + 1] + 1);
            if (i > 0 && i + 1 < len && (a[i + 1] - a[i - 1]) % 2 == 0) {
                int step = (a[i + 1] - a[i - 1]) / 2, cur = 3;
                if (i > 1 && a[i - 1] - a[i - 2] == step) cur += l[i - 1] - 1;
                if (i + 2 < len && a[i + 2] - a[i + 1] == step) cur += r[i + 1] - 1;
                res = Math.max(res, cur);
            }
        }
        return res;
    }
}

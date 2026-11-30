class Solution {
    public int[][] generateMatrix(int n) {
        int sqr = n * n;
        int arr[][] = new int[n][n];

        int top = 0;
        int bottom = n - 1;
        int left = 0;
        int right = n - 1;

        int k = 1;

        while(k <= sqr) {
            for(int i = left; i <= right; i++) {
                arr[top][i] = k;
                k++;
            }

            for(int i = top + 1; i <= bottom; i++) {
                arr[i][right] = k;
                k++;
            }

            for(int i = right - 1; i >= left; i--) {
                if(top == bottom) break;
                arr[bottom][i] = k;
                k++;
            }

            for(int i = bottom - 1; i >= top + 1; i--) {
                if(left == right) break;
                arr[i][left] = k;
                k++;
            }

            top++;bottom--;left++;right--;
        }

        return arr;
    }
}
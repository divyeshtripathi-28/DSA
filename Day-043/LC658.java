class Solution {
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        int closest = 0;

        for(int i = 1; i < arr.length; i++) {
            if(Math.abs(arr[i] - x) < Math.abs(arr[closest] - x)) {
                closest = i;
            }
        }

        int i = closest - 1, j = closest + 1;
        k--;

        while(i >= 0 && j < arr.length && k > 0) {
            if(Math.abs(arr[i] - x) <= Math.abs(arr[j] - x)) {
                i--;
                k--;
            } else {
                j++;
                k--;
            }
        }

        while(i >= 0 && k > 0) {
            i--;
            k--;
        }

        while(j < arr.length && k > 0) {
            j++;
            k--;
        }

        List<Integer> list = new ArrayList<>();

        for(int a = i + 1; a < j; a++) {
            list.add(arr[a]);
        }

        return list;
    }
}
class Solution {
    public boolean isPalindrome(String s) {
        int i = 0;
        int j = s.length() - 1;

        while(i < j) {
            if(s.charAt(i) != s.charAt(j)) {
                return false;
            }

            i++;
            j--;
        }

        return true;
    }

    public void backtrack(List<List<String>> list, List<String> arr, int i, String s) {
        if(i == s.length()) {
            list.add(new ArrayList<>(arr));
            return;
        }

        for(int start = i; start < s.length(); start++) {
            if(isPalindrome(s.substring(i, start + 1))) {
                arr.add(s.substring(i, start + 1));
                backtrack(list, arr, start + 1, s);
                arr.remove(arr.size() - 1);
            }
        }
    }

    public List<List<String>> partition(String s) {
        List<List<String>> list = new ArrayList<>();

        backtrack(list, new ArrayList<>(), 0, s);

        return list;
    }
}
class Solution {
    String longestPalindrome(String s) {
        int n = s.length();
        String ans = "";

        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                int l = i;
                int r = j;
                boolean ok = true;

                while (l < r) {
                    if (s.charAt(l) != s.charAt(r)) {
                        ok = false;
                        break;
                    }
                    l++;
                    r--;
                }

                if (ok && (j - i + 1) > ans.length()) {
                    ans = s.substring(i, j + 1);
                }
            }
        }

        return ans;
    }
}
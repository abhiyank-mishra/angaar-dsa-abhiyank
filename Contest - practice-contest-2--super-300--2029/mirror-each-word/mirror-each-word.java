class Solution {
    String reverseWords(String s) {
        String[] w = s.split(" ");
        String ans = "";
        
        for (int i = 0; i < w.length; i++) {
            String rev = "";
            for (int j = w[i].length() - 1; j >= 0; j--) {
                rev = rev + w[i].charAt(j);
            }
            ans = ans + rev;
            if (i < w.length - 1) {
                ans = ans + " ";
            }
        }
        
        return ans;
    }
}
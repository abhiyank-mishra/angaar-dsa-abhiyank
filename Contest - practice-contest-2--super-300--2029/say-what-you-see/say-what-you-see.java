class Solution {
    String countAndSay(int n) {
        String s = "1";

        for (int i = 1; i < n; i++) {
            String next = "";
            int j = 0;

            while (j < s.length()) {
                char c = s.charAt(j);
                int count = 0;

                while (j < s.length() && s.charAt(j) == c) {
                    j++;
                    count++;
                }

                next = next + count + c;
            }

            s = next;
        }

        return s;
    }
}
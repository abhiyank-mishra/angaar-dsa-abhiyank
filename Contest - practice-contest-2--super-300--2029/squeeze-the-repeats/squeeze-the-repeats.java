class Solution {
    int compress(char[] chars) {
        int i = 0;
        int k = 0;

        while (i < chars.length) {
            char c = chars[i];
            int count = 0;

            while (i < chars.length && chars[i] == c) {
                i++;
                count++;
            }

            chars[k++] = c;

            if (count > 1) {
                String s = String.valueOf(count);
                for (int j = 0; j < s.length(); j++) {
                    chars[k++] = s.charAt(j);
                }
            }
        }

        return k;
    }
}
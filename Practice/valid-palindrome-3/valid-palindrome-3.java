class Solution {
    public boolean isPalindrome(String s) {
        String st = s;
        int left =0;
        int right = s.length()-1;

        while(left<right){
            char temp = s.charAt(left);
            s.charAt(left) = s.charAt(right);
            s.charAt(right) = temp;

            left++;
            right--;
        }
        return st == s;
    }
}
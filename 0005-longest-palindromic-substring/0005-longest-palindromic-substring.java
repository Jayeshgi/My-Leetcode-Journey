class Solution {
    public String longestPalindrome(String s) {

        if (s == null || s.length() == 0) {
            return "";
        }

        String max = "";

        for (int i = 0; i < s.length(); i++) {

            for (int j = i; j < s.length(); j++) {

                int left = i;
                int right = j;
                boolean palindrome = true;

                while (left < right) {

                    if (s.charAt(left) != s.charAt(right)) {
                        palindrome = false;
                        break;
                    }

                    left++;
                    right--;
                }

                if (palindrome && (j - i + 1) > max.length()) {
                    max = s.substring(i, j + 1);
                }
            }
        }

        return max;
    }
}
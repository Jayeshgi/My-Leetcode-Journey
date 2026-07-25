class Solution {

    public String reverseWords(String s) {

        StringBuilder sb = new StringBuilder(s);

        int start = 0;

        for (int end = 0; end <= s.length(); end++) {

            if (end == s.length() || s.charAt(end) == ' ') {

                int left = start;
                int right = end - 1;

                while (left < right) {

                    char temp = sb.charAt(left);
                    sb.setCharAt(left, sb.charAt(right));
                    sb.setCharAt(right, temp);

                    left++;
                    right--;
                }

                start = end + 1;
            }
        }

        return sb.toString();
    }
}
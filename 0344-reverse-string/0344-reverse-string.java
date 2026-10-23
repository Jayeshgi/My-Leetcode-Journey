
class Solution {

    public void reverseStringhelper(char[] s, int start, int end) {

        if (start >= end) {
            return;
        }

        char temp = s[start];
        s[start] = s[end];
        s[end] = temp;

        reverseStringhelper(s, start + 1, end - 1);
    }

    public void reverseString(char[] s) {
        reverseStringhelper(s, 0, s.length - 1);
    }
}

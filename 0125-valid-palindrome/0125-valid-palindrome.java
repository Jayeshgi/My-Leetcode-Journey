class Solution {
    public boolean isPalindrome(String s) {
        if(s == null || s.length()== 0 ){
            return true;
        }
        s=s.toLowerCase();
        s=s.trim();
        String ans = "";
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (Character.isLetterOrDigit(c)) {
        ans += c;
        }
        }
        int  x=0;
        int y=ans.length()-1;
        while(x<y){
            if(ans.charAt(x)!=ans.charAt(y)){
                return false;
            }
            x++;
            y--;
        }
        return true;
    }
}
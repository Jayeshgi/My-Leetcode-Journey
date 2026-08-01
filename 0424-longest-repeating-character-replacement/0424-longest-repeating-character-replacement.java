class Solution {
    public int characterReplacement(String s, int k) {
        HashMap<Integer,Integer> mp = new HashMap<>();
        int i=0,j=0;
        int[] freq = new int[26];
        int maxFreq = Integer.MIN_VALUE;
        int ans=Integer.MIN_VALUE;
        while(i<=j && j<s.length()){
            freq[s.charAt(j)-'A']++;
            maxFreq = Math.max(maxFreq,freq[s.charAt(j)-'A']);

            while(j-i+1-maxFreq>k){
                freq[s.charAt(i)-'A']--;
                i++;
            }
            ans = Math.max(ans,j-i+1);
            j++;
        }
        return ans;
    }
}
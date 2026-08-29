class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int i=0,j=0,max=0;
        int n=nums.length;
        while(j<n){
            if(nums[j]==1){
                j++;
            }else{
                max=Math.max(j-i,max);
                i=j+1;
                j++;
            }
        }
        return Math.max(j-i,max);
    }
}
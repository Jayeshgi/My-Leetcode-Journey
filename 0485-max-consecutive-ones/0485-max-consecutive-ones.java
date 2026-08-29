class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int left =0;
        int count =0;
        int maxC = 0;
        for(int right =0;right < nums.length;right++){
            if(nums[right]==1){
                count++;
                maxC = Math.max(maxC,count);
            }else{
            count=0;
            left=right;
            }
        }
        return maxC;
    }
}
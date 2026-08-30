class Solution {
    public int dominantIndex(int[] nums) {
        int i,n=nums.length,in=0,max=0;
        for(i=0;i<n;i++){
            if(nums[i]>max){
                max=nums[i];
                in=i;
            }
        }
        for(i=0;i<n;i++){
            if(nums[i]!=max && nums[i]*2>max){
                return -1;
            }
        }
        return in;
    }
}
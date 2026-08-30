class Solution {
    public int pivotIndex(int[] nums) {
        int totalsum=0;
        for(int num : nums){
            totalsum +=num;
        }
        int currsum=0;
        for(int i =0; i<nums.length;i++){
            int rightsum=totalsum-currsum-nums[i];//2-2=0
            //2
            if(currsum==rightsum ){
                return i;
            }
                currsum +=nums[i];
            
        }
        return -1;
    }
}
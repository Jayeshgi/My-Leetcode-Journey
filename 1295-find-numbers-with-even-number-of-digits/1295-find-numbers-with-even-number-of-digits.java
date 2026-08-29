class Solution {
    public int findNumbers(int[] nums) {
        int count =0;
     for(int i = 0; i < nums.length; i++){
        int digit = nums[i];
        int number=0;
        while(digit>9){
            digit = digit/10;
            number++;
        }
        if(number%2 ==1){
            count++;
        }
       
     }   
      return count;
    }
}
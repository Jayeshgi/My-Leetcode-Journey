class Solution {
    public int[] sortedSquares(int[] nums) {
        int[] squaredarr = new int[nums.length];
        
        
        for(int i = 0; i < nums.length; i++){
            nums[i] = Math.abs(nums[i]);
                int num = nums[i];
                num = num*num;
                squaredarr[i] +=num;

        
        }
        Arrays.sort(squaredarr);
        return squaredarr;
    }
}
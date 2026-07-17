class Solution {
    public int[] nextGreaterElements(int[] nums) {
        int[] ans = new int[nums.length];
        Stack<Integer> stack = new Stack<>();
        int left =0;
         for(int right =0; right< ans.length; right++){
            ans[right]= -1;
         }
        for(int right =0; right< nums.length; right++){
            while(true){
            if(stack.isEmpty()){
                stack.push(right);
                break;
            }
            int idx = stack.peek();
            if(nums[right]>nums[idx]){
                ans[idx] = nums[right];
                stack.pop();
            }else{
                stack.push(right);
                break;
            }
            }
        }
        for(int right =0; right< nums.length; right++){
            while(true){
            if(stack.isEmpty()){
                stack.push(right);
                break;
            }
            int idx = stack.peek();
            if(nums[right]>nums[idx]){
                ans[idx] = nums[right];
                stack.pop();
            }else{
                stack.push(right);
                break;
            }
            }
        }   
        return ans;
    }
}
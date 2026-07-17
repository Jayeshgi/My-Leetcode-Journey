class Solution {
    public int[] nextGreaterElements(int[] nums) {
        int[] ans = new int[nums.length];
        Stack<Integer> stack = new Stack<>();
        Arrays.fill(ans,-1);
        for(int right =0; right< 2*nums.length; right++){
          int curr = right % nums.length;
            while(true){
            if(stack.isEmpty()){
                stack.push(curr);
                break;
            }
            int idx = stack.peek();
            if(nums[curr]>nums[idx]){
                ans[idx] = nums[curr];
                stack.pop();
            }else{
                stack.push(curr);
                break;
            }
        }
        }
       
        return ans;
    }
}
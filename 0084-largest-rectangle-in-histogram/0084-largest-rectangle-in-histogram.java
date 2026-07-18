class Solution {
    public int largestRectangleArea(int[] heights) {
        int n = heights.length;
        int nsei[] = new int[n];
        int psei[] = new int[n];
        int max=0;
        Stack<Integer> stack = new Stack<>();
        Arrays.fill(nsei, n);
        Arrays.fill(psei, -1);
        for(int i = 0; i < n; i++){
            while(true){
                if(stack.isEmpty()){
                    stack.push(i);
                    break;
                }
                int idx = stack.peek();
                if(heights[i]< heights[idx]){
                    nsei[idx]=i;
                    stack.pop();
                }
                else{
                    stack.push(i);
                    break;
                }
            }
        }
        stack.clear();
        for(int i = n-1; i >= 0; i--){
            while(true){
                if(stack.isEmpty()){
                    stack.push(i);
                    break;
                }
                int idx = stack.peek();
                if(heights[i]< heights[idx]){
                    psei[idx]=i;
                    stack.pop();
                }
                else{
                    stack.push(i);
                    break;
                }
            }
        }
        for(int i =0; i<n; i++){
            max = Math.max(max,heights[i]*(nsei[i]- psei[i]-1));
        }
        return max;
    }
}
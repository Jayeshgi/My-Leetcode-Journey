class Solution {
    public int trap(int[] height) {
        int water =0;

        int[] leftMaxs = new int[height.length];
        leftMaxs[0]= height[0];

        int[] rightMaxs = new int[height.length];
        rightMaxs[height.length-1]= height[height.length-1];

        for(int i =1; i < height.length-1; i++){
            leftMaxs[i]= Math.max(height[i],leftMaxs[i-1]);
        }

        for(int i =height.length-2; i >= 0; i--){
            rightMaxs[i]= Math.max(height[i],rightMaxs[i+1]);
        }

        for(int i =1; i < height.length-1; i++){
            water = water+ Math.min(leftMaxs[i],rightMaxs[i])- height[i];
        }
        return water;
    }
}
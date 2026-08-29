class Solution {
    public int[] sortedSquares(int[] nums) {
        return square(nums);
    }
    public static int[] square(int[] arr){

        for(int i =0 ; i<arr.length ; i++){
            arr[i] = arr[i]*arr[i];
        }

        Arrays.sort(arr);
        return arr;
    }
}
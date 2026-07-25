class Solution {
    public int maxProduct(int n) {

        char[] arr = Integer.toString(n).toCharArray();

        Arrays.sort(arr);

        int largest = arr[arr.length - 1] - '0';
        int secondLargest = arr[arr.length - 2] - '0';

        return largest * secondLargest;
    }
}
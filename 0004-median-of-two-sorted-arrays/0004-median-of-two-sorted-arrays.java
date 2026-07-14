class Solution {
    public static int[] mergeArray(int[] arr1, int[] arr2) {
        int len1 = arr1.length;
        int len2 = arr2.length;
        int[] merged = new int[len1 + len2];
        
        int i = 0, j = 0, k = 0;
        while (i < len1 && j < len2) {
            if (arr1[i] <= arr2[j]) {
                merged[k++] = arr1[i++];
            } else {
                merged[k++] = arr2[j++];
            }
        }
        
        while (i < len1) {
            merged[k++] = arr1[i++];
        }
        
        while (j < len2) {
            merged[k++] = arr2[j++];
        }
        
        return merged;
    }
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int[] mergedArray = mergeArray(nums1, nums2);
        int len = mergedArray.length;
        if(len % 2 == 1) {
           return mergedArray[len/2];
        } 
        return ((mergedArray[len / 2 - 1]) + (mergedArray[len / 2])) / 2.0;
    }
}
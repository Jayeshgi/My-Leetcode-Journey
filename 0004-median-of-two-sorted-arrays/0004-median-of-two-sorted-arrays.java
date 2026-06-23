import java.util.*;

class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {

        int m = nums1.length;
        int n = nums2.length;

        int[] mergedarr = new int[m + n];

        for(int i = 0; i < m; i++) {
            mergedarr[i] = nums1[i];
        }

        for(int i = 0; i < n; i++) {
            mergedarr[m + i] = nums2[i];
        }

        Arrays.sort(mergedarr);

        int len = m + n;

        if(len % 2 == 0) {
            return (mergedarr[len/2 - 1] + mergedarr[len/2]) / 2.0;
        }

        return mergedarr[len/2];
    }
}
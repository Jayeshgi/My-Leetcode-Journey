class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {

        int[] merged = new int[m + n];

        int k = 0;

        for (int i = 0; i < m; i++) {
            merged[k++] = nums1[i];
        }
        for (int i = 0; i < n; i++) {
            merged[k++] = nums2[i];
        }

        Arrays.sort(merged);

        for (int i = 0; i < m + n; i++) {
            nums1[i] = merged[i];
        }
    }
}


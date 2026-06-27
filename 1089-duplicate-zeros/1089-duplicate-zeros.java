class Solution {
    public void duplicateZeros(int[] arr) {

        int[] temp = new int[arr.length];

        int i = 0;
        int j = 0;

        while (i < arr.length && j < arr.length) {

            temp[j] = arr[i];

            if (arr[i] == 0 && j + 1 < arr.length) {
                j++;
                temp[j] = 0;
            }

            i++;
            j++;
        }

        for (i = 0; i < arr.length; i++) {
            arr[i] = temp[i];
        }
    }
}
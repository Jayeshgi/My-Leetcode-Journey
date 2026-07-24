import java.util.Arrays;

class Solution {
    public int thirdMax(int[] nums) {

        Arrays.sort(nums);

        int count = 1;

        // Traverse from the end
        for (int i = nums.length - 2; i >= 0; i--) {

            // Found a new distinct number
            if (nums[i] != nums[i + 1]) {
                count++;

                if (count == 3) {
                    return nums[i];
                }
            }
        }

        // Less than 3 distinct numbers
        return nums[nums.length - 1];
    }
}
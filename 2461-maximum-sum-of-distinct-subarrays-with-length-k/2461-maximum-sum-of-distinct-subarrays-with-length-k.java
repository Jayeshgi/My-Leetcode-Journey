class Solution {
    public long maximumSubarraySum(int[] nums, int k) {

        Map<Integer, Integer> map = new HashMap<>();
        long sum = 0;
        long max = 0;
        int dups = 0;

        // First window
        for (int i = 0; i < k; i++) {
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
            if (map.get(nums[i]) == 2) {
                dups++;
            }
            sum += nums[i];
        }

        if (dups == 0) {
            max = sum;
        }

        // Slide the window
        for (int i = k; i < nums.length; i++) {

            int add = nums[i];
            int remove = nums[i - k];

            // Add new element
            map.put(add, map.getOrDefault(add, 0) + 1);
            if (map.get(add) == 2) {
                dups++;
            }
            sum += add;

            // Remove old element
            if (map.get(remove) == 2) {
                dups--;
            }

            map.put(remove, map.get(remove) - 1);

            if (map.get(remove) == 0) {
                map.remove(remove);
            }

            sum -= remove;

            // Update answer
            if (dups == 0) {
                max = Math.max(max, sum);
            }
        }

        return max;
    }
}
class Solution {

    public boolean circularArrayLoop(int[] nums) {
        int n = nums.length;

        for (int i = 0; i < n; i++) {

            if (nums[i] == 0) continue;

            int slow = i;
            int fast = i;
            boolean forward = nums[i] > 0;

            while (true) {

                slow = next(nums, forward, slow);
                if (slow == -1) break;

                fast = next(nums, forward, fast);
                if (fast == -1) break;

                fast = next(nums, forward, fast);
                if (fast == -1) break;

                if (slow == fast) {
                    return true;
                }
            }

            // Mark this traversal as visited
            int curr = i;
            while (true) {
                int next = getNextIndex(nums, curr);

                if (nums[curr] == 0 || (nums[curr] > 0) != forward)
                    break;

                nums[curr] = 0;

                if (next == curr)
                    break;

                curr = next;
            }
        }

        return false;
    }

    private int next(int[] nums, boolean forward, int current) {

        boolean dir = nums[current] > 0;

        if (dir != forward)
            return -1;

        int next = getNextIndex(nums, current);

        // One-element loop
        if (next == current)
            return -1;

        return next;
    }

    private int getNextIndex(int[] nums, int current) {
        int n = nums.length;
        return ((current + nums[current]) % n + n) % n;
    }
}

class Solution {
    public int longestConsecutive(int[] nums) {
        if (nums.length == 0) {
            return 0;
        }

        Set<Integer> set = new HashSet<>();

        for (int i = 0; i < nums.length; i++) {
            set.add(nums[i]);
        }

        Integer[] ans = set.toArray(new Integer[0]);

        Arrays.sort(ans);

        int count = 1;
        int maxCount = 1;

        for (int i = 1; i < ans.length; i++) {

            if (ans[i] == ans[i - 1] + 1) {
                count++;
            } else {
                count = 1;
            }

            maxCount = Math.max(count, maxCount);
        }

        return maxCount;
    }
}

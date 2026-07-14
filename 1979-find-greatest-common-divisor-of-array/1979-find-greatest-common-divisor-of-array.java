class Solution {

    // Euclid's Algorithm
    public int gcd(int a, int b) {
        if (b == 0) {
            return a;
        }

        return gcd(b, a % b);
    }

    public int findGCD(int[] nums) {

        int min = nums[0];
        int max = nums[0];

        // Find smallest and largest element
        for (int num : nums) {
            min = Math.min(min, num);
            max = Math.max(max, num);
        }

        // Return GCD of smallest and largest
        return gcd(min, max);
    }
}
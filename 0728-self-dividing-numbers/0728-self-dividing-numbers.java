class Solution {

    public List<Integer> selfDividingNumbers(int left, int right) {

        List<Integer> list = new ArrayList<>();

        // Check every number from left to right
        for (int i = left; i <= right; i++) {

            int num = i;              // Copy of the original number
            boolean valid = true;     // Assume it is self-dividing

            while (num > 0) {

                int digit = num % 10;     // Get last digit

                // If digit is 0 OR original number is not divisible by digit
                if (digit == 0 || i % digit != 0) {
                    valid = false;
                    break;
                }

                // Remove the last digit
                num = num / 10;
            }

            // If every digit passed the test
            if (valid) {
                list.add(i);
            }
        }

        return list;
    }
}
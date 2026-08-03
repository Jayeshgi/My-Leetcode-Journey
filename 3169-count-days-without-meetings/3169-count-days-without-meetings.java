class Solution {
    public int countDays(int days, int[][] meetings) {

        Arrays.sort(meetings, (a, b) -> Integer.compare(a[0], b[0]));

        int freeDays = 0;

        // Current merged meeting interval
        int start = meetings[0][0];
        int end = meetings[0][1];

        // Free days before the first meeting
        freeDays += start - 1;

        for (int i = 1; i < meetings.length; i++) {

            int currStart = meetings[i][0];
            int currEnd = meetings[i][1];

            if (currStart <= end) {
                // Merge overlapping meetings
                end = Math.max(end, currEnd);
            } else {
                // Count free days between meetings
                freeDays += currStart - end - 1;

                // Start a new merged interval
                start = currStart;
                end = currEnd;
            }
        }

        // Free days after the last meeting
        freeDays += days - end;

        return freeDays;
    }
}
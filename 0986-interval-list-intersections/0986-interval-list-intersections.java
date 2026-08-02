import java.util.ArrayList;
import java.util.List;

class Solution {
    public int[][] intervalIntersection(int[][] firstList, int[][] secondList) {
        List<int[]> list = new ArrayList<>();

        int n = firstList.length;
        int m = secondList.length;

        int i = 0;
        int j = 0;


        while (i < n && j < m) {
            int start1 = firstList[i][0];
            int end1 = firstList[i][1];

            int start2 = secondList[j][0];
            int end2 = secondList[j][1];

            int startMax = Math.max(start1, start2);
            int endMin = Math.min(end1, end2);

            if (startMax <= endMin) {
                list.add(new int[]{startMax, endMin});
            }

            if (end1 < end2) {
                i++;
            } else {
                j++;
            }
        }

       int[][] res = new int[list.size()][2];

        for(int k = 0 ; k <list.size(); k++){

            res[k]= list.get(k);

        }

        return res;
}
}
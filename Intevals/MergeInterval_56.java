package Intevals;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MergeInterval_56 {
    public int[][] merge(int[][] intervals) {
        List<int[]> res = new ArrayList<>();
        int n = intervals.length;

        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        int[] curr = intervals[0];
        for(int i=1;i<n;i++) {
            //the next interval starts after this end
            if(curr[1]<intervals[i][0]) {
                res.add(curr);
                curr = intervals[i];
            } else {
                curr[1] = Math.max(curr[1], intervals[i][1]);
            }
        }

        res.add(curr);

        return res.toArray(new int[res.size()][]);
    }   
}

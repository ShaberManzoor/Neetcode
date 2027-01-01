package Intevals;

import java.util.Arrays;
import java.util.PriorityQueue;

public class MinInterval_1851 {
    public int[] minInterval(int[][] intervals, int[] queries) {
        // Step 1: Sort intervals by starting point
        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);

        // Step 2: Store queries with original indices
        int[][] sortedQueries = new int[queries.length][2];

        for (int i = 0; i < queries.length; i++) {
            sortedQueries[i][0] = queries[i];
            sortedQueries[i][1] = i;
        }

        // Sort queries by their values
        Arrays.sort(sortedQueries, (a, b) -> a[0] - b[0]);

        // Step 3: Min heap
        // Stores {interval size, right endpoint}
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> a[0] - b[0]
        );

        int[] ans = new int[queries.length];

        int j = 0;

        // Step 4: Process queries in sorted order
        for (int[] query : sortedQueries) {

            int q = query[0];
            int index = query[1];

            // Add intervals starting before or at q
            while (j < intervals.length &&
                   intervals[j][0] <= q) {

                int left = intervals[j][0];
                int right = intervals[j][1];

                int size = right - left + 1;

                pq.offer(new int[]{size, right});

                j++;
            }

            // Remove intervals that cannot contain q
            while (!pq.isEmpty() &&
                   pq.peek()[1] < q) {

                pq.poll();
            }

            // Minimum valid interval
            if (pq.isEmpty()) {
                ans[index] = -1;
            } else {
                ans[index] = pq.peek()[0];
            }
        }

        return ans;
    }
}

package Intevals;

import java.util.Collections;
import java.util.List;
import java.util.PriorityQueue;


// Definition of Interval:
public class Interval {
    public int start, end;
    public Interval(int start, int end) {
        this.start = start;
        this.end = end;
    }
}


class MeetingRoomsII_253 {
    public int minMeetingRooms(List<Interval> intervals) {
        int n = intervals.size();
        if(n<=1) return n;

        Collections.sort(intervals, (a,b) -> 
            Integer.compare(a.start, b.start));
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        int minRooms = 0;
        for(Interval interval: intervals) {
            if(!pq.isEmpty()) {
                //meeting ending earliest
                int earliest = pq.peek();
                if(earliest<=interval.start) {
                    pq.poll();
                }
            }
            pq.offer(interval.end);

            minRooms = Math.max(minRooms, pq.size());
        }

        return minRooms;
    }
}

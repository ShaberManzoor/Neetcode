package Greedy;

import java.util.TreeMap;

public class HandOfStraights_846 {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        int n = hand.length;
        if(n%groupSize!=0) return false;

        TreeMap<Integer, Integer> map = new TreeMap<>();
        for(int card: hand) {
            map.put(card, map.getOrDefault(card, 0) + 1);
        }

        while(!map.isEmpty()) {
            // smallest available card
            int first = map.firstKey();

            for(int i=0;i<groupSize;i++) {
                int card = first + i;

                if(!map.containsKey(card)) return false;

                int cnt = map.get(card);
                if(cnt==1) {
                    map.remove(card);
                } else {
                    map.put(card, cnt-1);
                }
            }
        }

        return true;
    }
}

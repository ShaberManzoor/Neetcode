package Greedy;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class PartitionLabels_763 {
    public List<Integer> partitionLabels(String s) {
        int n = s.length();
        if(n==1) return new ArrayList<>(Arrays.asList(1));

        // store the last occurence of the char
        int[] last = new int[26];

        for(int i=0;i<n;i++) {
            char ch = s.charAt(i);
            last[ch-'a'] = i;
        }

        List<Integer> res = new ArrayList<>();

        // start and end of the part
        int start = 0, end = 0;
        for(int i=0;i<n;i++) {
            end = Math.max(end, last[s.charAt(i)-'a']);

            if(i==end) {
                res.add(i - start + 1);
                start = i+1;
            }
        }

        return res;
    }
}

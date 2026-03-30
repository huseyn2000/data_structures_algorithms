package dsa;

import java.util.ArrayList;
import java.util.Arrays;

public class Task09HardMergeIntervals {
    public static void main(String[] args) {
        int[][] intervals = {{7, 8}, {1, 5}, {2, 4}, {4, 6}};
        ArrayList<int[]> res = merge(intervals);

        for (int[] interval : res)
            System.out.println(interval[0] + " " + interval[1]);
    }

    static ArrayList<int[]> merge(int[][] intervals) {

        // Sort intervals based on start values
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));


        ArrayList<int[]> res = new ArrayList<>();
        res.add(new int[]{intervals[0][0], intervals[0][1]});

        for (int i = 1; i < intervals.length; i++) {
            int[] last = res.get(res.size() - 1);
            int[] curr = intervals[i];

            // If current interval overlaps with the last merged interval,
            // merge them
            if (curr[0] <= last[1])
                last[1] = Math.max(last[1], curr[1]);
            else
                res.add(new int[]{curr[0], curr[1]});
        }

        return res;
    }

}

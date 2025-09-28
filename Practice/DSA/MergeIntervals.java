package DSA;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MergeIntervals {
    
    public int[][] merge(int[][] intervals) {
        System.out.println("\nStarting merge process...");
        
        // 1. Sort intervals based on start time
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
        System.out.println("After sorting intervals: " + Arrays.deepToString(intervals));
        
        // 2. Create list to store merged intervals
        List<int[]> merged = new ArrayList<>();
        
        // 3. Add first interval to result
        merged.add(intervals[0]);
        System.out.println("Added first interval: " + Arrays.toString(intervals[0]));
        
        // 4. Iterate through remaining intervals
        for (int i = 1; i < intervals.length; i++) {
            // Get the last interval from merged list
            int[] lastMerged = merged.get(merged.size() - 1);
            System.out.println("lastMerged is " + Arrays.toString(lastMerged));
            // Get current interval
            int[] current = intervals[i];
            System.out.println("current is " + Arrays.toString(current));
            System.out.println("\nProcessing interval " + (i+1) + ": " + Arrays.toString(current));
            System.out.println("Last merged interval: " + Arrays.toString(lastMerged));
            
            // If current interval overlaps with last merged interval
            if (lastMerged[1] >= current[0]) {
                // Merge them by updating the end time
                lastMerged[1] = Math.max(lastMerged[1], current[1]);
                System.out.println("Overlap found! Merged to: " + Arrays.toString(lastMerged));
            } else {
                // No overlap, add current interval to result
                merged.add(current);
                System.out.println("No overlap. Added new interval: " + Arrays.toString(current));
            }
            
            System.out.println("Current merged list: " + Arrays.deepToString(merged.toArray()));
        }
        
        // 5. Convert List to array
        return merged.toArray(new int[merged.size()][]);
    }

    public static void main(String[] args) {
        MergeIntervals solution = new MergeIntervals();
        
        // Test cases
        int[][] intervals1 = {{1,3}, {2,6}, {8,10}, {15,18}};
        int[][] intervals2 = {{1,4}, {4,5}};
        
        System.out.println("===========================================");
        System.out.println("Test Case 1: Multiple Overlapping Intervals");
        System.out.println("===========================================");
        System.out.println("Input: " + Arrays.deepToString(intervals1));
        System.out.println("Final Output: " + Arrays.deepToString(solution.merge(intervals1)));
        
        System.out.println("\n===========================================");
        System.out.println("Test Case 2: Adjacent Intervals");
        System.out.println("===========================================");
        System.out.println("Input: " + Arrays.deepToString(intervals2));
        System.out.println("Final Output: " + Arrays.deepToString(solution.merge(intervals2)));
        
        // Adding a more complex test case
        int[][] intervals3 = {{1,4}, {0,4}, {3,6}, {5,7}, {8,9}};
        System.out.println("\n===========================================");
        System.out.println("Test Case 3: Unsorted and Complex Overlaps");
        System.out.println("===========================================");
        System.out.println("Input: " + Arrays.deepToString(intervals3));
        System.out.println("Final Output: " + Arrays.deepToString(solution.merge(intervals3)));
    }
}

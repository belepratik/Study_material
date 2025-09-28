package DSA;

import java.util.*;

public class TrainPlatform {
    public static int findPlatforms(int[] arr, int[] dep) {
        int len = arr.length;
        int platformsNeeded = 1;  // Start with one platform
        int maxPlatforms = 1;     // Track the maximum platforms needed at any time
        
        Arrays.sort(arr);
        Arrays.sort(dep);
        
        int arrival = 1;    // Start from second train arrival
        int departure = 0;  // Start from first train departure
        
        while(arrival < len && departure < len) {
            System.out.print(" Arrival is "+ arr[arrival]);
            System.out.print(" Departure is "+ dep[departure]);
            System.out.print(" Platforms needed: "+ platformsNeeded);
            System.out.println();
            
            // If next event is arrival
            if(arr[arrival] <= dep[departure]) {
                platformsNeeded++;  // Need an additional platform
                arrival++;
            }
            // If next event is departure
            else {
                platformsNeeded--;  // Free up a platform
                departure++;
            }
            
            // Update maximum platforms needed
            maxPlatforms = Math.max(maxPlatforms, platformsNeeded);
        }
        
        return maxPlatforms;
}

    public static void main(String[] args) {
        int[] arrival = {900, 940, 950,1100,1500,1800};
        int[] departure = {910,1200, 1120, 1130,1900,2000};
        System.out.println("Minimum Platforms Required: " + findPlatforms(arrival, departure));
    }
}


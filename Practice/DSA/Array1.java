package DSA;

import java.util.HashMap;
import java.util.stream.IntStream;

public class Array1 {
    public int[] twoSum(int[] nums, int target) {
        // Create an array to store the result indices
        int[] result = new int[2];
        
        // Check each pair of numbers
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                // If we find two numbers that add up to target
                if (nums[i] + nums[j] == target) {
                    result[0] = i;
                    result[1] = j;
                    return result;
                }
            }
        }
        // If no solution is found (though the problem guarantees a solution)
        return result;
    }

     public int[] twoSumHash(int[] nums, int target) {
        // Create a HashMap to store number and its index
        HashMap<Integer, Integer> map = new HashMap<>();
        
        // One-pass through the array
        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            
            // If complement exists in map, we found our pair
            if (map.containsKey(complement)) {
                System.out.println("Yess " + map.containsKey(complement));
                return new int[] {map.get(complement), i};
            }
            
            // If not found, add current number and its index to map
            map.put(nums[i], i);
        }
        
        return new int[] {}; // No solution found
    }


    public int[] twoSumk(int[] nums, int target) {
        // Create an array to store the result indices
        int[] result = new int[2];
        
        // Check each pair of numbers
        int j=0;
        while(result[0]==0 &&result[1] ==0){
            j++;
            for(int i=0;i<nums.length-j;i++){
                if(nums[i]+nums[i+j]==target){
                    result[0]=i;
                    result[1]=i+j;
                    break;
                }
            }
        }
        // If no solution is found (though the problem guarantees a solution)
        return result;
    }

    public int[] twoSumStream(int[] nums, int target) {
    return IntStream.range(0, nums.length)
        .boxed()
        .flatMap(i -> 
            IntStream.range(i + 1, nums.length)
                .filter(j -> nums[i] + nums[j] == target)
                .mapToObj(j -> new int[]{i, j})
        )
        .findFirst()
        .orElse(new int[]{});
}

    public static void main(String[] args) {
        // Test case
        Array1 solution = new Array1();
        int[] nums = {2, 7, 11, 15};
        int target = 9;
        
        int[] result = solution.twoSum(nums, target);
        System.out.println("Indices: [" + result[0] + ", " + result[1] + "]");

        int[] result1 = solution.twoSumHash(nums, target);
        System.out.println("Indices: [" + result1[0] + ", " + result1[1] + "]");

        int[] result2 = solution.twoSumk(nums, target);
        System.out.println("Indices: [" + result2[0] + ", " + result2[1] + "]");

        int[] result3 = solution.twoSumStream(nums, target);
        System.out.println("Indices: [" + result3[0] + ", " + result3[1] + "]");
    }
}

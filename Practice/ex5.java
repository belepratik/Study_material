import java.util.Stack;

public class ex5 {
    public static void main(String[] args) {
        /*  input is int[] arr = {2,4,3,6,5,10};
            output should be like
            2-4
            4-6
            3-6
            6-10
            5-10
            10 - -1

            so basically we want the imidiate lager number and the comlexity should be O(n)
        */
        int[] arr = {2, 4, 3, 6, 5, 10};
        findNextGreater(arr);
    }
   private static void findNextGreater(int[] arr) {
        Stack<Integer> stack = new Stack<>();
        int[] result = new int[arr.length];  // Store results to print in order
        
        // First pass to find next greater elements
        for (int i = arr.length - 1; i >= 0; i--) {
            while (!stack.isEmpty() && stack.peek() <= arr[i]) {
                stack.pop();
            }
            result[i] = stack.isEmpty() ? -1 : stack.peek();
            stack.push(arr[i]);
        }
        
        // Print results in original order
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i] + " - " + result[i]);
        }
    }
}
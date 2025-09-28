package misc;

import java.util.Stack;

public class StackExample {
    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<>();
        
        // Pushing elements onto the stack
        stack.push(10);
        stack.push(20);
        stack.push(30);
        
        System.out.println("Stack: " + stack);
        
        // Popping elements from the stack
        int topElement = stack.pop();
        System.out.println("Popped Element: " + topElement);
        System.out.println("Stack after pop: " + stack);
        
        // Peeking the top element
        int peekElement = stack.peek();
        System.out.println("Top Element: " + peekElement);
        
        // Checking if the stack is empty
        boolean isEmpty = stack.isEmpty();
        System.out.println("Is stack empty? " + isEmpty);
    }
}

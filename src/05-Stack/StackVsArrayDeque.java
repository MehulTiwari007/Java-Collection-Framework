import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Stack;

public class StackVsArrayDeque {

    public static void main(String[] args) {

        Stack<String> stack = new Stack<>();

        stack.push("Java");
        stack.push("Spring");

        Deque<String> deque = new ArrayDeque<>();

        deque.push("Java");
        deque.push("Spring");

        System.out.println("Stack: " + stack);
        System.out.println("ArrayDeque: " + deque);

        System.out.println("Stack top: " + stack.peek());
        System.out.println("Deque top: " + deque.peek());
    }
}
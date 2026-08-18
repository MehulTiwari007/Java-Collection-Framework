import java.util.Stack;

public class StackEmpty {

    public static void main(String[] args) {

        Stack<Integer> stack = new Stack<>();

        System.out.println(stack.empty());

        stack.push(10);
        stack.push(20);

        System.out.println(stack.empty());

        stack.pop();
        stack.pop();

        System.out.println(stack.empty());
    }
}
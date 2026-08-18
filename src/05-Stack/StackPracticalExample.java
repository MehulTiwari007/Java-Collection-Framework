import java.util.Stack;

public class StackPracticalExample {

    public static void main(String[] args) {

        String text = "Java";

        Stack<Character> stack = new Stack<>();

        for (char ch : text.toCharArray()) {
            stack.push(ch);
        }

        String result = "";

        while (!stack.empty()) {
            result = result + stack.pop();
        }

        System.out.println(result);
    }
}
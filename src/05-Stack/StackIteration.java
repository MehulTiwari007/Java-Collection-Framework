import java.util.Iterator;
import java.util.Stack;

public class StackIteration {

    public static void main(String[] args) {

        Stack<String> stack = new Stack<>();

        stack.push("Java");
        stack.push("Spring");
        stack.push("SQL");

        for (String value : stack) {
            System.out.println(value);
        }

        System.out.println();

        Iterator<String> iterator = stack.iterator();

        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
    }
}
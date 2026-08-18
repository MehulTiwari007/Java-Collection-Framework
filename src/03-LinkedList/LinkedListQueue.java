import java.util.LinkedList;

public class LinkedListQueue {

    public static void main(String[] args) {

        LinkedList<String> queue = new LinkedList<>();

        queue.offer("Mehul");
        queue.offer("Rahul");
        queue.offer("Aman");

        System.out.println(queue);

        System.out.println(queue.peek());

        System.out.println(queue.poll());

        System.out.println(queue);
    }
}
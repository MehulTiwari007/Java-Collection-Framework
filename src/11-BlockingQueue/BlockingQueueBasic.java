import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class BlockingQueueBasic {

    public static void main(String[] args) throws InterruptedException {

        BlockingQueue<String> queue = new LinkedBlockingQueue<>();

        queue.put("Java");
        queue.put("Spring");
        queue.put("SQL");

        System.out.println(queue);

        System.out.println(queue.take());
        System.out.println(queue);
    }
}
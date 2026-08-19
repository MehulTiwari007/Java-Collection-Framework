import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class BlockingQueuePutTake {

    public static void main(String[] args) throws InterruptedException {

        BlockingQueue<Integer> queue = new LinkedBlockingQueue<>(2);

        queue.put(10);
        queue.put(20);

        System.out.println("Queue: " + queue);

        System.out.println("Removed: " + queue.take());
        System.out.println("Queue: " + queue);
    }
}
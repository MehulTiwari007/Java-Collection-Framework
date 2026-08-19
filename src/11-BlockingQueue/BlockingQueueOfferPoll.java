import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class BlockingQueueOfferPoll {

    public static void main(String[] args) {

        BlockingQueue<Integer> queue = new ArrayBlockingQueue<>(2);

        System.out.println(queue.offer(10));
        System.out.println(queue.offer(20));
        System.out.println(queue.offer(30));

        System.out.println(queue);

        System.out.println(queue.poll());
        System.out.println(queue);
    }
}
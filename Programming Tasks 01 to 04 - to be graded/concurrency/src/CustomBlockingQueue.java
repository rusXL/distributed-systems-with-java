import java.util.LinkedList;

public class CustomBlockingQueue<T> {
    private final LinkedList<T> queue = new LinkedList<>();

    public CustomBlockingQueue() {
    }

    public void put(T item) {
        synchronized (queue) {
            queue.addLast(item);
            queue.notifyAll(); // notify waiting threads
        }
    }

    public T take() throws InterruptedException {
        synchronized (queue) {
            while (queue.isEmpty()) {
                queue.wait(); // must wait on the queue object
            }
            return queue.removeFirst();
        }
    }
}

package src;

import java.util.LinkedList;

public class CustomBlockingQueue<T> {

    private final LinkedList<T> queue = new LinkedList<>();

    public CustomBlockingQueue() {
    }

    public synchronized void put(T item) {
        boolean wasEmpty = queue.isEmpty();
        queue.addLast(item);
        if (wasEmpty) {
            notifyAll();
        }
    }

    public synchronized T take() throws InterruptedException {
        while (queue.isEmpty()) {
            wait();
        }
        return queue.removeFirst();
    }
}

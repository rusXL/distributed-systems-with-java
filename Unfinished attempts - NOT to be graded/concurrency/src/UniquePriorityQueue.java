import java.util.HashSet;
import java.util.PriorityQueue;

public class UniquePriorityQueue {
    private PriorityQueue<Long> heap = new PriorityQueue<>();
    private HashSet<Long> set = new HashSet<>();

    // Add element if not already present
    public boolean add(long val) {
        if (set.add(val)) { // set.add returns true if val was not present
            heap.add(val);
            return true;
        }
        return false;
    }

    // Pop the smallest element
    public Long pop() {
        Long smallest = heap.poll();
        if (smallest != null) {
            set.remove(smallest);
        }
        return smallest;
    }

    // Check if empty
    public boolean isEmpty() {
        return heap.isEmpty();
    }

    public int size() {
        return heap.size();
    }

    public static void main(String[] args) {
        UniquePriorityQueue queue = new UniquePriorityQueue();
        queue.add(1);
        queue.add(2);
        queue.add(3);

        while (queue.size() < 30) {
            long smallest = queue.pop();
            System.out.print(smallest + " ");

            queue.add(smallest * 2);
            queue.add(smallest * 3);
            queue.add(smallest * 5);
        }
    }
}

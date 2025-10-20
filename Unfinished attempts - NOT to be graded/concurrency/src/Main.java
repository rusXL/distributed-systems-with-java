
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {
    public static void main(String[] args) throws InterruptedException {

        // queues
        CustomBlockingQueue<Long> mergeToCopy = new CustomBlockingQueue<>();

        CustomBlockingQueue<Long> copyToPrint = new CustomBlockingQueue<>();
        CustomBlockingQueue<Long> copyToMult2 = new CustomBlockingQueue<>();
        CustomBlockingQueue<Long> copyToMult3 = new CustomBlockingQueue<>();
        CustomBlockingQueue<Long> copyToMult5 = new CustomBlockingQueue<>();

        CustomBlockingQueue<Long> mult2ToMerge = new CustomBlockingQueue<>();
        CustomBlockingQueue<Long> mult3ToMerge = new CustomBlockingQueue<>();
        CustomBlockingQueue<Long> mult5ToMerge = new CustomBlockingQueue<>();

        // stop after generating N numbers
        final int N = 100;
        CountDownLatch latch = new CountDownLatch(N);

        // tasks
        Copy copy = new Copy(mergeToCopy, List.of(copyToPrint, copyToMult2, copyToMult3, copyToMult5));

        Print print = new Print(copyToPrint, latch);
        Multiplier mult2 = new Multiplier(copyToMult2, mult2ToMerge, 2);
        Multiplier mult3 = new Multiplier(copyToMult3, mult3ToMerge, 3);
        Multiplier mult5 = new Multiplier(copyToMult5, mult5ToMerge, 5);

        Merge merge = new Merge(List.of(mult2ToMerge, mult3ToMerge, mult5ToMerge), mergeToCopy);

        List<Runnable> tasks = List.of(copy, print, mult2, mult3, mult5, merge);

        // thread pool
        ExecutorService executor = Executors.newFixedThreadPool(tasks.size());

        // start all tasks
        for (Runnable task : tasks) {
            executor.submit(task);
        }

        // flash 1 to the copy queue, which starts the process
        mergeToCopy.put(1L);

        // wait for print to flag finished
        latch.await();

        executor.shutdownNow();
    }
}

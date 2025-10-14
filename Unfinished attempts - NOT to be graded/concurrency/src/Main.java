package src;

import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.LinkedBlockingQueue;

public class Main {

    public static void main(String[] args) throws InterruptedException {

        // queues
        BlockingQueue<Long> mergeToCopy = new LinkedBlockingQueue<>();

        BlockingQueue<Long> copyToPrint = new LinkedBlockingQueue<>();
        BlockingQueue<Long> copyToMult2 = new LinkedBlockingQueue<>();
        BlockingQueue<Long> copyToMult3 = new LinkedBlockingQueue<>();
        BlockingQueue<Long> copyToMult5 = new LinkedBlockingQueue<>();

        BlockingQueue<Long> mult2ToMerge = new LinkedBlockingQueue<>();
        BlockingQueue<Long> mult3ToMerge = new LinkedBlockingQueue<>();
        BlockingQueue<Long> mult5ToMerge = new LinkedBlockingQueue<>();

        // stop after generating N numbers
        final int N = Integer.parseInt(args[0]);
        CountDownLatch latch = new CountDownLatch(N);

        // tasks
        Copy copy = new Copy(mergeToCopy, List.of(copyToPrint, copyToMult2, copyToMult3, copyToMult5));

        Print print = new Print(copyToPrint, latch);
        Multiplier mult2 = new Multiplier(copyToMult2, mult2ToMerge, 2);
        Multiplier mult3 = new Multiplier(copyToMult3, mult3ToMerge, 3);
        Multiplier mult5 = new Multiplier(copyToMult5, mult5ToMerge, 5);

        Merge merge = new Merge(List.of(mult2ToMerge, mult3ToMerge, mult5ToMerge), mergeToCopy);

        // threads
        Thread copyThread = new Thread(copy); // waits for number, then passses to print, and mults

        Thread mult2Thread = new Thread(mult2); // waits for number, then passes to merge
        Thread mult3Thread = new Thread(mult3);
        Thread mult5Thread = new Thread(mult5);

        Thread mergeThread = new Thread(merge); // waits for the 3 numbers, then takes minimal and passes to copy

        Thread printThread = new Thread(print); // waits for number, then prints and counts down

        List<Thread> threads = List.of(copyThread, printThread, mult2Thread, mult3Thread, mult5Thread, mergeThread);

        // start all threads
        for (Thread t : threads) {
            t.start();
        }

        // flash 1 to the copy queue, which starts the process
        mergeToCopy.put(1L);

        // wait for print to flag finished
        latch.await();
        for (Thread t : threads) {
            // interrupt threads
            t.interrupt();
        }
    }
}
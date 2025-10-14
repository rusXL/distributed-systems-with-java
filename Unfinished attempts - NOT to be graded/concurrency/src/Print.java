package src;

import java.util.concurrent.CountDownLatch;

public class Print extends Task<CustomBlockingQueue<Long>, Void> {
    private final CountDownLatch latch;

    public Print(CustomBlockingQueue<Long> in, CountDownLatch latch) {
        super(in, null);
        this.latch = latch;
    }

    @Override
    public void run() {
        try {
            while (latch.getCount() > 0) {
                long val = in.take();
                System.out.print(val + ", ");
                latch.countDown();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
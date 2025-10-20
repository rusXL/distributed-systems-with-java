
import java.util.concurrent.CountDownLatch;

public class Print extends Task<CustomBlockingQueue<Long>, Void> {
    private final CountDownLatch latch;

    public Print(CustomBlockingQueue<Long> in, CountDownLatch latch) {
        super(in, null);
        this.latch = latch;
    }

    @Override
    protected void play() throws InterruptedException {
        while (!Thread.interrupted() && latch.getCount() > 0) {
            long val = in.take();
            System.out.print(val + ", ");
            latch.countDown();
        }
    }
}
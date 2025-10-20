
import java.util.concurrent.CountDownLatch;

public class Print extends Task<CustomBlockingQueue<Long>, Void> {
    private final CountDownLatch latch;

    public Print(CustomBlockingQueue<Long> in, CountDownLatch latch) {
        super(in, null);
        this.latch = latch;
    }

    @Override
    protected boolean play() throws InterruptedException {
        if (latch.getCount() > 0) {
            long val = in.take();
            System.out.print(val + ", ");
            latch.countDown();
            return true;
        } else {
            return false; // signal Task to stop
        }
    }
}
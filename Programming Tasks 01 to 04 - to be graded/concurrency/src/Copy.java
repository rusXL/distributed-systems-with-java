import java.util.List;

public class Copy extends Task<CustomBlockingQueue<Long>, List<CustomBlockingQueue<Long>>> {

    public Copy(CustomBlockingQueue<Long> in, List<CustomBlockingQueue<Long>> outs) {
        super(in, outs);
    }

    @Override
    protected void play() throws InterruptedException {
        while (!Thread.interrupted()) {
            long val = in.take();
            for (CustomBlockingQueue<Long> q : out) {
                q.put(val);
            }
        }
    }
}
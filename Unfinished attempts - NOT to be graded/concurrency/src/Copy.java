import java.util.List;

public class Copy extends Task<CustomBlockingQueue<Long>, List<CustomBlockingQueue<Long>>> {

    public Copy(CustomBlockingQueue<Long> in, List<CustomBlockingQueue<Long>> outs) {
        super(in, outs);
    }

    @Override
    protected boolean play() throws InterruptedException {
        long val = in.take();
        for (CustomBlockingQueue<Long> q : out) {
            q.put(val);
        }
        return true;
    }
}
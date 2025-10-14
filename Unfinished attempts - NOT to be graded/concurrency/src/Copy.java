package src;

import java.util.List;
import java.util.concurrent.BlockingQueue;

public class Copy extends Task<BlockingQueue<Long>, List<BlockingQueue<Long>>> {

    public Copy(BlockingQueue<Long> in, List<BlockingQueue<Long>> outs) {
        super(in, outs);
    }

    @Override
    public void run() {
        try {
            while (true) {
                long val = in.take();
                for (BlockingQueue<Long> q : out) {
                    q.put(val);
                }
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
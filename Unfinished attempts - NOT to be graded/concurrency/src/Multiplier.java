package src;

import java.util.concurrent.BlockingQueue;

public class Multiplier extends Task<BlockingQueue<Long>, BlockingQueue<Long>> {
    private final int factor;

    public Multiplier(BlockingQueue<Long> in, BlockingQueue<Long> out, int factor) {
        super(in, out);
        this.factor = factor;
    }

    @Override
    public void run() {
        try {
            while (true) {
                long val = in.take();
                out.put(val * factor);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
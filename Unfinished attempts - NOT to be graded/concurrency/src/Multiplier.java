package src;

public class Multiplier extends Task<CustomBlockingQueue<Long>, CustomBlockingQueue<Long>> {
    private final int factor;

    public Multiplier(CustomBlockingQueue<Long> in, CustomBlockingQueue<Long> out, int factor) {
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
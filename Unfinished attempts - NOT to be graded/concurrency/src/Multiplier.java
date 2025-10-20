
public class Multiplier extends Task<CustomBlockingQueue<Long>, CustomBlockingQueue<Long>> {
    private final int factor;

    public Multiplier(CustomBlockingQueue<Long> in, CustomBlockingQueue<Long> out, int factor) {
        super(in, out);
        this.factor = factor;
    }

    @Override
    protected void play() throws InterruptedException {
        while (!Thread.interrupted()) {
            long val = in.take();
            out.put(val * factor);
        }
    }
}
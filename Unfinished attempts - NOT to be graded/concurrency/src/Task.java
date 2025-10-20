
public abstract class Task<I, O> implements Runnable {
    protected final I in;
    protected final O out;

    public Task(I in, O out) {
        this.in = in;
        this.out = out;
    }

    protected abstract void play() throws InterruptedException;

    @Override
    public void run() {
        try {
            play();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

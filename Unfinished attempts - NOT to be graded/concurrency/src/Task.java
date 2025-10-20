
public abstract class Task<I, O> implements Runnable {
    protected final I in;
    protected final O out;

    public Task(I in, O out) {
        this.in = in;
        this.out = out;
    }

    /**
     * @return false if the task is finished and should stop, true otherwise.
     */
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

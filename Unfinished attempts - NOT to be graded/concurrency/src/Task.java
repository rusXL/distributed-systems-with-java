package src;

public abstract class Task<I, O> implements Runnable {
    protected final I in;
    protected final O out;

    public Task(I in, O out) {
        this.in = in;
        this.out = out;
    }
}
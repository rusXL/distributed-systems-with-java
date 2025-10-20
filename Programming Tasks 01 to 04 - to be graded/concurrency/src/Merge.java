
import java.util.List;

public class Merge extends Task<List<CustomBlockingQueue<Long>>, CustomBlockingQueue<Long>> {

    private final Long[] values;

    public Merge(List<CustomBlockingQueue<Long>> ins, CustomBlockingQueue<Long> out) {
        super(ins, out);
        this.values = new Long[in.size()];
    }

    @Override
    protected void play() throws InterruptedException {
        while (!Thread.interrupted()) {
            // get from queue 2, 3, 5
            for (int i = 0; i < in.size(); i++) {
                if (values[i] == null) {
                    values[i] = in.get(i).take(); // get queue and take from that queue
                }
            }

            // compute min value
            long minVal = values[0];
            for (int i = 1; i < values.length; i++) {
                if (values[i] < minVal) {
                    minVal = values[i];
                }
            }

            // mark as flashed
            // if we were to have 2 equal elements say values = [4,4,6],
            // then it will mark both 4s as flashed
            for (int i = 0; i < in.size(); i++) {
                if (values[i] == minVal) {
                    values[i] = null;
                }
            }

            // flash to copy
            out.put(minVal);
        }
    }
}

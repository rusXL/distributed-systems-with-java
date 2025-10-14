package src;

import java.util.List;

public class Merge extends Task<List<CustomBlockingQueue<Long>>, CustomBlockingQueue<Long>> {

    public Merge(List<CustomBlockingQueue<Long>> ins, CustomBlockingQueue<Long> out) {
        super(ins, out);
    }

    @Override
    public void run() {
        Long[] values = new Long[in.size()]; // 3

        try {
            while (true) {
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
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

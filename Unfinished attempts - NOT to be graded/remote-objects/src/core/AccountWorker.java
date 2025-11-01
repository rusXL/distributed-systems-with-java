package core;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

public class AccountWorker implements Runnable {
  private final int id;
  private final AtomicInteger[] balances;
  private final BlockingQueue<Integer> queue = new LinkedBlockingQueue<>();

  public AccountWorker(int id, AtomicInteger[] balances) {
    this.id = id;
    this.balances = balances;
  }

  public void schedule(int amount) {
    queue.add(amount); // negative = withdraw, positive = deposit
  }

  @Override
  public void run() {
    try {
      while (!Thread.interrupted()) {
        int amount = queue.take();

        // simulate long action 3-10 sec
        Thread.sleep(3000 + (long) (Math.random() * 7000));

        balances[id].addAndGet(amount);
        System.out.println("INFO: Operation on account " + id);
      }
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
    }
  }
}

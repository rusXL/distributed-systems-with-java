package core;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;

public class Bank {
  private final AtomicInteger[] balances = new AtomicInteger[10];
  private final AccountWorker[] workers = new AccountWorker[10];
  private final ExecutorService executor = Executors.newFixedThreadPool(10);

  public Bank() {
    for (int i = 0; i < balances.length; i++) {
      balances[i] = new AtomicInteger(10_000);
      workers[i] = new AccountWorker(i, balances);
      executor.submit(workers[i]);
    }
  }

  public void transfer(int fromIdx, int toIdx, int amount) {
    if ((fromIdx < 0 || fromIdx > 10) || (toIdx < 0 || toIdx > 10) || amount <= 0) {
      throw new IllegalArgumentException();
    }

    workers[fromIdx].schedule(-amount); // withdraw
    workers[toIdx].schedule(amount); // deposit
  }

  public int[] audit() {
    int[] snapshot = new int[balances.length];

    for (int i = 0; i < balances.length; i++) {
      snapshot[i] = balances[i].get();
    }

    return snapshot;
  }

  public int total() {
    int sum = 0;

    for (AtomicInteger b : balances) {
      sum += b.get();
    }

    return sum;
  }
}

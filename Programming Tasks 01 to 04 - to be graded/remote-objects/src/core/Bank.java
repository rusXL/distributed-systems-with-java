package core;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Bank {
  private final int ACCOUNTS = 10;

  private final AccountWorker[] workers = new AccountWorker[ACCOUNTS];
  private final ExecutorService executor = Executors.newFixedThreadPool(ACCOUNTS);

  public Bank() {
    for (int i = 0; i < ACCOUNTS; i++) {
      workers[i] = new AccountWorker(i);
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
    int[] snapshot = new int[ACCOUNTS];

    for (int i = 0; i < ACCOUNTS; i++) {
      snapshot[i] = workers[i].balance();
    }

    return snapshot;
  }

  public int total() {
    int sum = 0;

    for (int i = 0; i < ACCOUNTS; i++) {
      sum += workers[i].balance();
    }

    return sum;
  }
}

package RMI;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

import core.Bank;

public class Server {
  public static void start(Bank bank) throws Exception {
    BankRemote bankRemote = new BankRemote(bank); // remote object (implemented skeleton)

    Registry registry = LocateRegistry.createRegistry(1099);
    registry.rebind("Bank", bankRemote);

    System.out.println("RMI server running.");
  }
}

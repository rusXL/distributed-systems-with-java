package RMI;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

import core.Bank;

public class BankRemote extends UnicastRemoteObject implements IBankRemote {
  private final Bank bank;

  public BankRemote(Bank bank) throws RemoteException {
    super();
    this.bank = bank;
  }

  @Override
  public void transfer(int fromId, int toId, int amount)
      throws RemoteException {
    this.bank.transfer(fromId, toId, amount);
  }

  @Override
  public int[] audit() throws RemoteException {
    return this.bank.audit();
  }

  @Override
  public int total() throws RemoteException {
    return this.bank.total();
  }
}
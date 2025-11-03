package RMI;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface IBankRemote extends Remote {
  void transfer(int fromId, int toId, int amount) throws RemoteException;

  int[] audit() throws RemoteException;

  int total() throws RemoteException;
}
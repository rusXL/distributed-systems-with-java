package SOAP;

import jakarta.jws.WebService;

import core.Bank;

@WebService(endpointInterface = "SOAP.IBankService", serviceName = "Bank")
public class BankService implements IBankService {
  private final Bank bank;

  public BankService(Bank bank) {
    this.bank = bank;
  }

  @Override
  public void transfer(int fromIdx, int toIdx, int amount) {
    this.bank.transfer(fromIdx, toIdx, amount);
  }

  @Override
  public int[] audit() {
    return this.bank.audit();
  }

  @Override
  public int total() {
    return this.bank.total();
  }
}

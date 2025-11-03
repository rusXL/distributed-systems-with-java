package SOAP;

import jakarta.xml.ws.Endpoint;

import core.Bank;

public class Server {
  public static void start(Bank bank) {
    BankService soapService = new BankService(bank); // remote object (implemented interface)

    String url = "http://localhost:8080/bank";
    Endpoint.publish(url, soapService);

    System.out.println("SOAP service running.");
  }
}
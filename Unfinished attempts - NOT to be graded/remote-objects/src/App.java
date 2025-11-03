import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.net.URI;
import java.net.URL;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

import javax.xml.namespace.QName;
import jakarta.xml.ws.Service;
import java.util.Scanner;

import RMI.IBankRemote;
import SOAP.IBankService;
import core.Bank;

public class App {
  public static void main(String[] args) throws Exception {
    ExecutorService executor = Executors.newFixedThreadPool(2);
    Bank bank = new Bank();

    // --- Start RMI server in background ---
    executor.submit(() -> {
      try {
        RMI.Server.start(bank); // call existing RMI Server main
      } catch (Exception e) {
        e.printStackTrace();
      }
    });

    // --- Start SOAP server in background ---
    executor.submit(() -> {
      try {
        SOAP.Server.start(bank); // call existing SOAP Server main
      } catch (Exception e) {
        e.printStackTrace();
      }
    });

    // Wait a bit for servers to start
    Thread.sleep(10000);

    // --- Connect to RMI server ---
    Registry registry = LocateRegistry.getRegistry("localhost", 1099);
    IBankRemote rmiBank = (IBankRemote) registry.lookup("Bank"); // stub / client proxy

    // --- Connect to SOAP server ---
    URL wsdlURL = URI.create("http://localhost:8888/bank?wsdl").toURL();
    QName qname = new QName("http://SOAP/", "Bank");
    IBankService soapBank = Service.create(wsdlURL, qname).getPort(IBankService.class); // client proxy

    // --- CLI ---
    Scanner scanner = new Scanner(System.in);
    System.out.println("1 - Transfer (RMI)");
    System.out.println("2 - Audit (SOAP)");
    System.out.println("3 - Total Funds (SOAP)");
    System.out.println("0 - Exit");

    while (true) {
      System.out.print("Option: ");
      String option = scanner.nextLine();

      switch (option) {
        case "1":
          try {
            System.out.print("From account ID: ");
            int fromId = Integer.parseInt(scanner.nextLine());

            System.out.print("To account ID: ");
            int toId = Integer.parseInt(scanner.nextLine());

            System.out.print("Amount: ");
            int amount = Integer.parseInt(scanner.nextLine());

            rmiBank.transfer(fromId, toId, amount);
            System.out.println("Transfer successful!\n");
          } catch (NumberFormatException e) {
            System.err.println("Invalid number format.\n");
          } catch (Exception e) {
            System.err.println("Error" + e + "\n");
          }
          break;

        case "2":
          int[] snapshot = soapBank.audit();

          for (int i = 0; i < snapshot.length; i++) {
            System.out.println("Account #" + i + ": " + snapshot[i]);
          }

          System.out.println();
          break;

        case "3":
          int total = soapBank.total();
          System.out.println("Totals: " + total + "\n");
          break;

        case "0":
          System.out.println("Exiting...");
          scanner.close();
          return;

        default:
          System.out.println("Invalid option \n");
      }
    }
  }
}

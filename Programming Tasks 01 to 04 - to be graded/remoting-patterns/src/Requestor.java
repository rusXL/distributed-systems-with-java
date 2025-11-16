import java.io.IOException;

public class Requestor {
  private final Marshaller marshaller = new Marshaller();
  private final ClientRequestHandler clientRequestHandler = new ClientRequestHandler();

  public String invoke(String serverHost, int serverPort, String method, String arg) throws IOException {
    String invocationData = method + "|" + arg;

    byte[] message = marshaller.serialize(invocationData);

    return clientRequestHandler.send(serverHost, serverPort, message);
  }
}

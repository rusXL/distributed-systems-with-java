public class ClientProxy implements IRemoteObject {
  private final Requestor requestor = new Requestor();
  private final String serverHost;
  private final int serverPort;
  // also object name, but we omit it for simplicity

  public ClientProxy(String serverHost, int serverPort) {
    this.serverHost = serverHost;
    this.serverPort = serverPort;
  }

  @Override
  public String hello(String name) throws Exception {
    String result = requestor.invoke(this.serverHost, this.serverPort, "hello", name);

    if (result == "Error") {
      throw new Exception("Error");
    } else {
      return result;
    }
  }

  @Override
  public String goodbye(String name) throws Exception {
    String result = requestor.invoke(this.serverHost, this.serverPort, "goodbye", name);

    if (result == "Error") {
      throw new Exception("Error");
    } else {
      return result;
    }
  }
}

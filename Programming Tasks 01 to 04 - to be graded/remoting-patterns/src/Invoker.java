// simple Invoker (bind to a single remote object)
public class Invoker {
  private final RemoteObject remoteObject = new RemoteObject();
  private final Marshaller marshaller = new Marshaller();

  public byte[] invoke(byte[] message) {
    String request = marshaller.deserialize(message);

    String[] parts = request.split("\\|", 2);
    String method = parts[0];
    String arg = parts[1];

    return switch (method) {
      case "hello" -> marshaller.serialize(remoteObject.hello(arg));
      case "goodbye" -> marshaller.serialize(remoteObject.goodbye(arg));
      default -> marshaller.serialize("Error");
    };
  }
}

public class RemoteObject implements IRemoteObject {
  @Override
  public String hello(String name) {
    return "Hello, " + name + "!";
  }

  @Override
  public String goodbye(String name) {
    return name + ", I'm afraid this is a farewell.";
  }
}

public class Marshaller {
  public byte[] serialize(String data) {
    return data.getBytes();
  }

  public String deserialize(byte[] buffer) {
    return new String(buffer);
  }
}

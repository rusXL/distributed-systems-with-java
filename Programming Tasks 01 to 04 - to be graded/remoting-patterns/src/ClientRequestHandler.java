import java.io.*;
import java.net.*;

// sync for simplicity
public class ClientRequestHandler {
  private final Marshaller marshaller = new Marshaller();

  public String send(String serverHost, int serverPort, byte[] message) throws IOException {
    try (Socket socket = new Socket(serverHost, serverPort);
        OutputStream out = socket.getOutputStream();
        InputStream in = socket.getInputStream()) {

      out.write(message);
      out.flush();

      byte[] buffer = new byte[256];
      in.read(buffer);

      return marshaller.deserialize(buffer);
    }
  }
}

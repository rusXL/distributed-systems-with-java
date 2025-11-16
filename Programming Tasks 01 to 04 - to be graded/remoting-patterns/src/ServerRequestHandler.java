import java.io.*;
import java.net.*;
import java.util.concurrent.*;

// simple TCP server
public class ServerRequestHandler {
  private final ExecutorService executor;
  private final ServerSocket server;
  private boolean running = true;

  private final Invoker invoker;

  public ServerRequestHandler(int port) throws IOException {
    this.executor = Executors.newFixedThreadPool(10);
    this.invoker = new Invoker();
    this.server = new ServerSocket(port);
  }

  public void start() {
    while (running) {
      try {
        Socket client = server.accept();
        executor.submit(() -> handleConnection(client));
      } catch (IOException e) {
        if (running)
          e.printStackTrace();
      }
    }
  }

  public void handleConnection(Socket socket) {
    try (
        socket;
        OutputStream out = socket.getOutputStream();
        InputStream in = socket.getInputStream()) {

      byte[] buffer = new byte[256];
      in.read(buffer);

      byte[] response = this.invoker.invoke(buffer);
      out.write(response);
      out.flush();
    } catch (IOException e) {
      e.printStackTrace();
    }
  }

  public void shutdown() {
    this.running = false;
    this.executor.shutdownNow();
  }
}

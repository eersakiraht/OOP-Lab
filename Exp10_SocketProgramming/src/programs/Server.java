// Tharika sree R
// 2117250020477

package programs;
import java.io.*; import java.net.*;

public class Server {
  public static void main(String[] a) throws Exception {
        InetAddress ip = InetAddress.getLocalHost();
        System.out.println("Host Name : " + ip.getHostName());
        System.out.println("IP Address : " + ip.getHostAddress());

        ServerSocket ss = new ServerSocket(5000);
        System.out.println("Server: Waiting...");

        for (int i = 1; i <= 2; i++) {
            Socket s = ss.accept();
            System.out.println("Client Connected");
            BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
            System.out.println("Server: Received: " + in.readLine());
            new PrintWriter(s.getOutputStream(), true).println("Welcome Client");

            System.out.println("Server: Connection Closed");
            System.out.println("Tharika sree R");
            System.out.println("2117250020477");
            s.close();
        }
        ss.close();
    }
}

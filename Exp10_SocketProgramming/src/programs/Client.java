// Tharika sree R
// 2117250020477

package programs;
import java.io.*; import java.net.*;

public class Client {
    public static void main(String[] a) {
        try {
            Socket s = new Socket("localhost", 5000);
            System.out.println("Client: Connected Successfully");

            PrintWriter out = new PrintWriter(s.getOutputStream(), true);
            BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));

            out.println("Hello Server");
            System.out.println("Client: Hello Server");
            System.out.println("Client: Reply: " + in.readLine());

            in.close(); out.close(); s.close();
            System.out.println("Client: Socket Closed");

        } catch (UnknownHostException e) {
            System.out.println("Invalid host name.");
        } catch (IOException e) {
            System.out.println("Unable to connect to the server.");
        }
        System.out.println("Tharika sree R");
        System.out.println("2117250020477");
    }
}

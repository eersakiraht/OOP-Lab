# Exp 10 - Client Server Connection using Sockets

## Program

### Server.java

```java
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
```

### Client.java

```java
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
```

## Output

### Output 1 (Server)

![Output 1 (Server)](output/server-1.png)

### Output 1 (Client)

![Output 1 (Client)](output/client-1.png)

### Output 2 (Server)

![Output 2 (Server)](output/server-2.png)

### Output 2 (Client)

![Output 2 (Client)](output/client-2.png)

### Output 3

![Output 3](output/3.png)

### Output 4 (Server)

![Output 4 (Server)](output/server-4.png)

### Output 4 (Client)

![Output 4 (Client)](output/client-4.png)

### Output 5

![Output 5](output/5.png)

### Output 6

![Output 6](output/6.png)

### Output 7 (Server)

![Output 7 (Server)](output/server-7.png)

### Output 7 (Client)

![Output 7 (Client)](output/client-7.png)

### Output 8

![Output 8](output/8.png)

### Output 9

![Output 9](output/9.png)

### Output 10

![Output 10](output/10.png)

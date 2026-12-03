# Exp 12 - Multithreaded Server using Java RMI

## Program

### TaskService.java

```java
// Tharika sree R
// 2117250020477

import java.rmi.*;

public interface TaskService extends Remote {
    String executeTask(String clientId, int duration) throws RemoteException;
}
```

### Server.java

```java
// Tharika sree R
// 2117250020477

import java.rmi.*; import java.rmi.registry.*; import java.rmi.server.*;

class TaskServiceImpl extends UnicastRemoteObject implements TaskService {
    static int count = 0;

    TaskServiceImpl() throws RemoteException { super(); }

    public String executeTask(String clientId, int duration) throws RemoteException {
        int id;
        synchronized (TaskServiceImpl.class) { id = ++count; }

        String t = Thread.currentThread().getName();
        System.out.println("Server: " + t + " Processing Request " + id + " from " + clientId);

        try { Thread.sleep(duration); } catch (Exception e) {}

        System.out.println("Server: " + t + " Completed Request " + id + " from " + clientId);
        return clientId + " task completed in " + duration + " ms";
    }
}

public class Server {
    public static void main(String[] a) throws Exception {
        LocateRegistry.createRegistry(1099);
        Naming.rebind("rmi://localhost:1099/TaskServer", new TaskServiceImpl());
        System.out.println("Server Ready");
        System.out.println("Tharika sree R");
        System.out.println("2117250020477");
    }
}
```

### Client.java

```java
// Tharika sree R
// 2117250020477

import java.rmi.*; import java.util.Scanner;

public class Client {
    public static void main(String[] a) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of clients: ");
        int n = sc.nextInt();

        String[] ids = new String[n];
        int[] dur = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter Client ID and duration (ms) for client " + (i + 1) + ": ");
            ids[i] = sc.next();
            dur[i] = sc.nextInt();
        }

        long start = System.currentTimeMillis();

        Thread[] th = new Thread[n];
        for (int i = 0; i < n; i++) {
            final String id = ids[i];
            final int d = dur[i];

            th[i] = new Thread(() -> {
                try {
                    TaskService s = (TaskService) Naming.lookup("rmi://localhost:1099/TaskServer");
                    long t1 = System.currentTimeMillis();
                    System.out.println(id + ": Request Sent");
                    String r = s.executeTask(id, d);
                    System.out.println(r + " (took " + (System.currentTimeMillis() - t1) + " ms)");
                } catch (Exception e) {
                    System.out.println("Client Error: " + e.getMessage());
                }
            });
            th[i].start();
        }

        for (Thread t : th) {
            try { t.join(); } catch (Exception e) {}
        }

        System.out.println("\nTotal time = " + (System.currentTimeMillis() - start) + " ms");
        System.out.println("Tharika sree R");
        System.out.println("2117250020477");
        sc.close();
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

### Output 8 (Server)

![Output 8 (Server)](output/server-8.png)

### Output 8 (Client)

![Output 8 (Client)](output/client-8.png)

### Output 9

![Output 9](output/9.png)

### Output 10 (Server)

![Output 10 (Server)](output/server-10.png)

### Output 10 (Client)

![Output 10 (Client)](output/client-10.png)

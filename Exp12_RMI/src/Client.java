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

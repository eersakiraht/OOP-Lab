// Tharika sree R
// 2117250020477

package programs;

class Runner extends Thread {
    String n;
    int d;
    static String w = null;

    Runner(String n, int d) {
        this.n = n;
        this.d = d;
    }

    public void run() {
        for (int i = 1; i <= 10; i++) {
            System.out.println(n + " : " + i);
            try { Thread.sleep(d); } catch (Exception e) {}
        }

        System.out.println(n + " Finished!");
        synchronized (Runner.class) {
            if (w == null) {
                w = n;
                System.out.println(n + " Wins the Race!");
                System.out.println("Tharika sree R");
                System.out.println("2117250020477");
            }
        }
    }
}

public class Task11 {
    public static void main(String[] args) {
        Runner a = new Runner("Runner A", 1000);
        Runner b = new Runner("Runner B", 1000);

        b.start();
        a.start();
    }
}

# Exp 8 - Multithreaded Race

## Program

```java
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
```

## Output

### Output 1

![Output 1](output/1.png)

### Output 2

![Output 2](output/2.png)

### Output 3

![Output 3](output/3.png)

### Output 4

![Output 4](output/4.png)

### Output 5

![Output 5](output/5.png)

### Output 6

![Output 6](output/6.png)

### Output 7

![Output 7](output/7.png)

### Output 8

![Output 8](output/8.png)

### Output 9

![Output 9](output/9.png)

### Output 10

![Output 10](output/10.png)

# Exp 9 - Generic Binary Tree with DFS and BFS

## Program

```java
// Tharika sree R
// 2117250020477

package programs;
import java.util.*;

class Node<T> {
    T data; Node<T> left, right;
    Node(T d) { data = d; }
}

public class Task11 {

    static <T> void pre(Node<T> n) {
        if (n == null) return;
        System.out.print(n.data + " "); pre(n.left); pre(n.right);
    }

    static <T> void in(Node<T> n) {
        if (n == null) return;
        in(n.left); System.out.print(n.data + " "); in(n.right);
    }

    static <T> void post(Node<T> n) {
        if (n == null) return;
        post(n.left); post(n.right); System.out.print(n.data + " ");
    }

    static <T> void bfs(Node<T> root) {
        if (root == null) { System.out.print("Tree is empty"); return; }
        Queue<Node<T>> q = new LinkedList<>();
        q.add(root);
        while (!q.isEmpty()) {
            Node<T> n = q.poll();
            System.out.print(n.data + " ");
            if (n.left != null) q.add(n.left);
            if (n.right != null) q.add(n.right);
        }
    }

    public static void main(String[] a) {

        Node<Integer> r = new Node<>(1);
        r.left = new Node<>(2);
        r.right = new Node<>(3);
        r.left.left = new Node<>(4);
        r.left.right = new Node<>(5);
        r.right.left = new Node<>(6);
        r.right.right = new Node<>(7);

        System.out.print("Level Order = "); bfs(r);
        System.out.println("\nTharika sree R");
        System.out.println("2117250020477");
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

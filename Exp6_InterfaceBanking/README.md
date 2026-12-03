# Exp 6 - Banking System using Interfaces

## Program

```java
// Tharika sree R
// 2117250020477

package programs;
import java.util.Scanner;

interface Bank {
    void deposit(double amount);
    void withdraw(double amount);
    void checkBalance();
}

class Account implements Bank {
    private double balance;

    public Account(double balance) {
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid deposit amount");
        } else {
            balance += amount;
            System.out.println("Deposit successful, Balance = " + balance);
        }
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount");
        } else if (amount > balance) {
            System.out.println("Insufficient balance");
        } else {
            balance -= amount;
            System.out.println("Withdrawal successful, Balance = " + balance);
        }
    }

    public void checkBalance() {
        System.out.println("Balance = " + balance);
    }
}

public class Task11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter initial balance: ");
        Bank acc = new Account(sc.nextDouble());

        while (true) {
            System.out.print("\n1.Deposit 2.Withdraw 3.Balance 4.Exit\nEnter choice: ");
            int choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("Enter amount: ");
                acc.deposit(sc.nextDouble());
            } else if (choice == 2) {
                System.out.print("Enter amount: ");
                acc.withdraw(sc.nextDouble());
            } else if (choice == 3) {
                acc.checkBalance();
            } else if (choice == 4) {
                System.out.println("Exiting");
                break;
            } else {
                System.out.println("Invalid choice");
            }
        }

        sc.close();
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

# Exp 4 - Classes and Objects (Car)

## Program

```java
//---------------
//Tharika sree R
//2117250020477
//---------------

package com.tharika;

class Car {
	String model, color;
	void start() { System.out.println(model + " (" + color + ") has started."); }
	void stop() { System.out.println(model + " (" + color + ") has stopped."); }
}

public class CarDemo {
	public static void main(String[] args) {
		Car c1 = new Car(); c1.model = "Tesla Model 3"; c1.color = "Red";
		c1.start(); c1.stop();

		Car c2 = new Car();
		c2.start();

		Car c3 = new Car(); c3.model = "Honda Civic"; c3.color = "Blue";
		c3.start();

		Car c4 = new Car(); c4.model = "BMW X5"; c4.color = "Black";
		Car c5 = new Car(); c5.model = "Audi A4"; c5.color = "White";
		c4.start(); c5.start();

		Car c6 = new Car(); c6.model = "Maruti Swift"; c6.color = "Grey";
		c6.start();

		Car c7 = new Car(); c7.model = "Hyundai Creta"; c7.color = "Silver";
		c7.stop();

		Car c8 = new Car(); c8.model = "Kia Seltos"; c8.color = "Red";
		c8.start(); c8.color = "Blue"; c8.start();

		Car c9 = new Car(); c9.model = ""; c9.color = "";
		c9.start();

		Car c10 = new Car(); c10.model = "Toyota Fortuner"; c10.color = "White";
		c10.start(); c10.start();

		Car c11 = new Car(); c11.model = "Mahindra XUV700"; c11.color = "Brown";
		c11.start(); c11.stop(); c11.start();

		System.out.println("---------------");
		System.out.println("Tharika sree R");
		System.out.println("2117250020477");
		System.out.println("---------------");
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

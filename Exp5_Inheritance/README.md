# Exp 5 - Inheritance (Shape, Circle, Rectangle)

## Program

```java
//---------------
//Tharika sree R
//2117250020477
//---------------

package com.tharika;
import java.util.Scanner;

class Shape { }
class Circle extends Shape {
	double radius;
	double calculateArea() { return 3.14 * radius * radius; }
}
class Rectangle extends Shape {
	double length, width;
	double calculateArea() { return length * width; }
}

public class Demo {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Circle c = new Circle();
		Rectangle r = new Rectangle();
		System.out.print("Enter Radius: ");
		c.radius = sc.nextDouble();
		System.out.print("Enter Length: ");
		r.length = sc.nextDouble();
		System.out.print("Enter Width: ");
		r.width = sc.nextDouble();
		System.out.println("Area of Circle = " + c.calculateArea());
		System.out.println("Area of Rectangle = " + r.calculateArea());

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

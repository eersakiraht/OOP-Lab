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

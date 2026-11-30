package org.hierachy;
//child 1
public class Circle extends Shape {
	public void circleMethod() {
		System.out.println("Circle method was called");
	}
	public static void main(String[]args) {
	   Circle cm = new Circle();
	   cm.circleMethod();
	   cm.objectshape();
	}
}
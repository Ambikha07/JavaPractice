package org.hierachy;
//child 2
public class Rectangle extends Shape{
	public void rectangleMethod() {
		System.out.println("Rectangle method was called");
	}
	public static void main(String[]args) {
		Rectangle rm = new Rectangle();
		rm.rectangleMethod();
		rm.objectshape();
		}
}

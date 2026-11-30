package org.methodoverride2;

public class Circle extends Shape {
	@Override
	public void draw() {
		super.draw();
		System.out.println("Circle is being drawn");
	}
	public static void main(String[] args) {
		Circle c=new Circle();
		c.draw();
	}
}

package org.test2;

public class Circle extends Shape {
	@Override
	public void draw() {
		System.out.println("Circle is drawn");	
	}
	public static void main(String[] args) {
		Circle c = new Circle();
		c.draw();
	}
}


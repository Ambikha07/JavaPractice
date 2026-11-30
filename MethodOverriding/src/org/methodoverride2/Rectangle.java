package org.methodoverride2;

public class Rectangle extends Shape {
	@Override
	public void draw() {
		super.draw();
		System.out.println("Rectangle is being drawn");
	}
	public static void main(String[] args) {
		Rectangle r=new Rectangle();
		r.draw();
	}
}

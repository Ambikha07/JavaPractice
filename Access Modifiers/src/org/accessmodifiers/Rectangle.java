package org.accessmodifiers;
public class Rectangle extends Shape{
	@Override
	public void calculateArea(int l,int b) {
		System.out.println("Length:"+l);
		System.out.println("Width:"+b);
		System.out.println("Area of Rectangle:"+(l*b));
	}
	public static void main(String[] args) {
		Rectangle r = new Rectangle();
		r.calculateArea(5, 4);
	}

}

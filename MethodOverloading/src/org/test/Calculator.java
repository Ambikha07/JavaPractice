package org.test;

public class Calculator {
	private void add(int a,int b) {
		 System.out.println("a="+a);
		 System.out.println("b="+a);
	 }
	private void add(int c,int d,int e) {
		 System.out.println("c="+c);
		 System.out.println("d="+d);
		 System.out.println("e="+e);
	 }
	private void add(double f,double g) {
		 System.out.println("f="+f);
		 System.out.println("g="+g);
	}
	public static void main(String[] args) {
		Calculator cal = new Calculator();
		cal.add(10, 20);
		cal.add(30, 40, 50);
		cal.add(60, 70);
}
}


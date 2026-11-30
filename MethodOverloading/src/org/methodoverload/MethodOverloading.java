package org.methodoverload;
public class MethodOverloading {
private void addtwo(int a,int b ){
	System.out.println("Sum of two integers:" + (a+b));
}
private void addthree(int a,int b,int c ){
	System.out.println("Sum of three integers:" + (a+b+c));
}
private void adddouble(double a,double b ){
	System.out.println("Sum of two doubles:" + (a+b));
}
public static void main(String[] args) {
	MethodOverloading m=new MethodOverloading();
	m.addtwo(7, 8);
	m.addthree(10, 10, 10);
	m.adddouble(6.25d, 6.25d);
}
}

package org.methodoverload1;

public class MethodOverload {
	private void area(int a){
		System.out.println("Area of Square:" + (a*a));
	}
	private void rectangle(int l,int b ){
		System.out.println("Area of Rectangle:" + (l*b));
	}

public static void main(String[] args) {
	MethodOverload m=new MethodOverload();
	m.area(5);
	m.rectangle(5, 4);
}
}


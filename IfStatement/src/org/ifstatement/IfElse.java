package org.ifstatement;

public class IfElse {
	private void check(int a) {
		System.out.println("Enter a number:"+a);
		if (a%2==0) {
			System.out.println("Even Number");
			}
			else {
			System.out.println("Odd Number");
			}
	}
public static void main(String[] args) {
	IfElse i=new IfElse();
	i.check(7);
}
}

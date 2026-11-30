package org.calculation;
public class Addition implements Operation{
@Override
public void calculate(int a, int b) {
	System.out.println("Sum:" +(a+b));
}
public static void main(String[] args) {
	Addition a = new Addition();
	a.calculate(10, 20);
}
}



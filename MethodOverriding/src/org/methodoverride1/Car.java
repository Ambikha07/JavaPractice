package org.methodoverride1;
public class Car extends Vehicle{
	@Override
	public void run() {
		//super.run();
		System.out.println("Car is running");
	}
	public static void main(String[] args) {
		Car c=new Car();
		c.run();
	}
}

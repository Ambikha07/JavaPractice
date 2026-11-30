package org.test1;

public class Car implements Vehicle{
	@Override
	public void start() {
		System.out.println("Car Started");	
	}
	public void stop() {
		System.out.println("Car Stopped");	
	}
	public static void main(String[] args) {
		Car c = new Car();
		c.start();
		c.stop();
	}
}

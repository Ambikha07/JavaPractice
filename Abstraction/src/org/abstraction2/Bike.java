package org.abstraction2;

public class Bike extends Vehicle{
	@Override
	public void start() {
		System.out.println("Bike Started");
	}
	public static void main(String[] args) {
		Bike b = new Bike();
		b.start();
		b.stop();
	}
}

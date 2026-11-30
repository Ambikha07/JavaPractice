package org.test;

public class Dog extends Animal{
	@Override
	public void sound() {
		System.out.println("Dog barks");
		//super.sound();
	}
	public static void main(String[] args) {
		Dog dog = new Dog();
		dog.sound();
	}
}
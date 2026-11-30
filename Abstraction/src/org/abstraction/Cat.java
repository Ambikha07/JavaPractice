package org.abstraction;

public class Cat implements Animal {
	@Override
	public void sound() {
		System.out.println("Cat says:Meow");
	}
	public static void main(String[] args) {
		Cat c = new Cat();
		c.sound();
	}
}

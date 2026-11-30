package org.test;

public class Cat extends Animal {
	@Override
	public void sound() {
		System.out.println("Cat meows");
		//super.sound();
	}
	public static void main(String[] args) {
		Cat cat = new Cat();
		cat.sound();
	}
}

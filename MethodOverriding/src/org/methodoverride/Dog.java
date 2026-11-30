package org.methodoverride;

public class Dog extends Animal{
	@Override
	public void makeSound() {
		//super.makeSound();
		System.out.println("Dog says: Bark");
	}
	public static void main(String[] args) {
		Dog d = new Dog();
		d.makeSound();
	}
}

package org.accessmodifiers1;

public class Dog extends Animal{
	@Override
	public void makeSound() {
		System.out.println("Dog says:Bark");
	}
	public static void main(String[] args) {
		Dog d = new Dog();
		d.makeSound();
	}
}

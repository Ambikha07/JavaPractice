package org.single;
//child
public class Dog extends Animal {
	private void bark() {
		System.out.println("Dog barks");
	}
public static void main(String[]args) {
	Dog d = new Dog();
	d.bark();
	d.eat();
}
}

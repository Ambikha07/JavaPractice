package org.multi;

public class Child extends Parent {
	public void car() {
		System.out.println("child has car");
	}
public static void main(String[]args) {
	Child c = new Child();
	c.property();
	c.house();
	c.car();
}

}

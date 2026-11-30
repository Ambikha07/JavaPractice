package org.reallifeexample;

public class Light implements Appliance {
	@Override
	public void turnon() {
		System.out.println("Light is turned on");
	}
	public static void main(String[] args) {
		Light l = new Light();
		l.turnon();
	}
}
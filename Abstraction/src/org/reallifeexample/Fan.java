package org.reallifeexample;

public class Fan implements Appliance {
	@Override
	public void turnon() {
		System.out.println("Fan is turned on");
	}
	public static void main(String[] args) {
		Fan f = new Fan();
		f.turnon();
	}
}

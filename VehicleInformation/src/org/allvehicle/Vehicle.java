package org.allvehicle;

import org.fourwheeler.FourWheeler;
import org.threewheeler.ThreeWheeler;
import org.twowheeler.TwoWheeler;

public class Vehicle {
	private void vehicleNecessary() {
		System.out.println("Vehicle is Necessary for Transformation");
	}
	public static void main(String[] args) {
		Vehicle v=new Vehicle();
		v.vehicleNecessary();
		TwoWheeler t=new TwoWheeler();
		t.bike();
		t.cycle();
		ThreeWheeler th=new ThreeWheeler();
		th.auto();
		FourWheeler fw=new FourWheeler();
		fw.car();
		fw.bus();
		fw.lorry();
		
		
}
}
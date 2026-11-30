package org.phone;
public class InternalStorage {
	private void processorName() {
		System.out.println("processorName:snapdragon");
	}
	private void ramSize() {
		System.out.println("Ram size:8GB");
	}
	public static void main(String[]args) {
		ExternalStorage es = new ExternalStorage();
		es.size();
		InternalStorage in = new InternalStorage();
		in.processorName();
		in.ramSize();
	}
}


package org.methodoverload3;
public class HDFC extends Bank {
	@Override
	public void getInterestRate() {
		super.getInterestRate();
		System.out.println("HDFC Interest rate:7%");
	}
	public static void main(String[] args) {
		HDFC h = new HDFC();
		h.getInterestRate();
	}
}
package org.methodoverload3;
public class SBI extends Bank {
	@Override
	public void getInterestRate() {
		super.getInterestRate();
		System.out.println("SBI Interest rate:6.5%");
	}
	public static void main(String[] args) {
		SBI s = new SBI();
		s.getInterestRate();
	}
}

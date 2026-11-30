package org.referencevalue;

public class SBI extends Bank {
	@Override
	public void getInterestRate() {
		System.out.println("Interest rate:6.5%");
	}
	public static void main(String[] args) {
		Bank bank = new SBI();
		bank.getInterestRate();
	}
}

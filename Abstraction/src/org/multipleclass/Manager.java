package org.multipleclass;

public class Manager implements Employee {
	@Override
	public void calculateSalary() {
		System.out.println("Name:John");
	}
	@Override
	public void displayDetails() {
		System.out.println("Salary:50000");
		
	}
	public static void main(String[] args) {
		Manager m = new Manager();
		m.calculateSalary();
		m.displayDetails();
	}
}

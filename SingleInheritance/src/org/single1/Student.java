package org.single1;
//child
public class Student extends Person {
	public void marks() {
		System.out.println("marks: 85");
	}
	public static void main(String[] args) {
		Student s = new Student();
		s.name();
		s.marks();
		
	}
	}

package org.college;
public class Student {
private void studentDetails() {
	System.out.println("Student name: Arun");
	System.out.println("Student department: Computer Science");
	System.out.println("Student id: 101");
	System.out.println("Hostel name: ABC Hostel");
	System.out.println("Department name: Computer Science");
}
public static void main(String[] args) {
	College c = new College();
	c.collegeName();
	c.collegeCode();
	c.collegeRank();
	Student s = new Student();
	s.studentDetails();
	
}
}

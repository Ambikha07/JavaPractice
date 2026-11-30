//Question 4: My Phone
package org.phone;
public class PhoneInfo {
private void phoneName() {
	System.out.println("redmi");
}
private void phonelemiNo() {
	System.out.println("343546566756");
}
private void camera() {
	System.out.println("500 pixel");
}
private void storage() {
	System.out.println("32 GB");
}
private void osName() {
	System.out.println("redmi note+");
}
public static void main (String[]args) {
	PhoneInfo p = new PhoneInfo();
	p.phoneName();
	p.phonelemiNo();
	p.camera();
	p.storage();
	p.osName();
}
}

package ReadData;

public class College {
	public static void main(String[] args) {
		StudentDetails c = new StudentDetails();
		System.out.println(c.getNum());
		c.setNum(400);
		System.out.println("The new number is:"+ c.getNum());
	}
}

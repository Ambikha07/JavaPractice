package StaticVariable;

public class StaticVariable {
static int a =0;
public static void main(String[] args) {
	StaticVariable s=new StaticVariable();
	StaticVariable s1=new StaticVariable();
	s.a++;
	s1.a++;
	System.out.println("Final value:"+a);
}
}

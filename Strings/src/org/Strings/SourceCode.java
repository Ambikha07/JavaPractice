package org.Strings;

public class SourceCode {
public static void main(String[] args) {
	   //    0123456- index postion  //n-1 =29//index position starts with 0
String s1 = "Java is a programming language";
String s2 = "java is a programming language";
//           1234567                          //n= length =30//length starts with 1

String s3 = "ROSE";
String s4 = "";
String s5 = " sun flower ";

char a = s1.charAt(0);
System.out.println(a);

int b = s1.indexOf('p');
System.out.println(b);

String c = s2.toUpperCase();
System.out.println(c);

String d = s3.toLowerCase();
System.out.println(d);

boolean e = s4.isEmpty();
System.out.println(e);

boolean f = s1.startsWith("j");//case sensitive
System.out.println(f);

boolean g = s1.endsWith("e");
System.out.println(g);
System.out.println("----------------------------");
boolean h = s1.contains("Java");
System.out.println(h);

boolean i = s1.equals(s2);
System.out.println(i);

boolean j = s1.equalsIgnoreCase(s2);
System.out.println(j);

int k = s1.length();
System.out.println(k);

 String l = s1.replace("a", "#");
 System.out.println(l);
   
 String m = s1.replaceAll("Java", "maven");
 System.out.println(m);
 
String n = s5.trim();//wont remove in btw space
System.out.println(n);

String o = s1.substring(8);
System.out.println(o);

String p = s1.substring(8,11);//wont print end index's val
System.out.println(p);

String[] r = s1.split("a");
System.out.println(r[0]);
System.out.println(r[1]);
System.out.println(r[2]);
System.out.println(r[3]);
System.out.println(r[4]);
System.out.println(r[5]);
System.out.println(r[6]);
int v = s1.compareTo(s2);//ASCII VALUES
System.out.println(v);
//J(74)  a v a p r o g r a m m i n g
//j(106) a v a p r o g r a m m i n g
//(-)
//-------------------------------
//32

}
}
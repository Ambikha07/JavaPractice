package org.list;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Practise {
public static void main(String[] args) {
	List ob = new ArrayList<>();
	ob.add(0, "Ambi");
	ob.add(10);
	ob.add("Atchu");
	ob.add("Arul");
	System.out.println(ob);
	
	int c = ob.size();
	System.out.println(c);
	
	Object d = ob.get(3);
	System.out.println(d);
	
	Boolean e = ob.contains("Arul");
	System.out.println(e);
	
	//foreach
	for(Object f:ob) {
		System.out.println(f);
	}
	System.out.println("__________");
	//for 
	for(int i=0;i<ob.size();i++) {
		Object g=ob.get(i);
		System.out.println(g);
	}
	
//Integers:
	List<Integer> num1 = new LinkedList();
	num1.add(10);
	num1.add(20);
	num1.add(30);
	num1.add(40);
	num1.add(50);
	
	List<Integer> num2 = new LinkedList();
	num2.add(10);
	num2.add(20);
	num2.add(30);
	num2.add(40);
	num2.add(50);
	
	//num1.addAll(num2);
	//System.out.println(num1);
	
	//num1.retainAll(num2);
	//System.out.println(num1);
	
	
	num1.removeAll(num2);//It prints only the duplicate values
	System.out.println(num1);
	
}
}

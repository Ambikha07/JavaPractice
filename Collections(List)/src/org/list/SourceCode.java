package org.list;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class SourceCode {
public static void main(String[] args) {
	List li =new ArrayList();
	li.add(10);
	li.add("kumar");
	li.add("Ambi");
	li.add('m');
	li.add("kumar");
	System.out.println(li);
	
	li.add(3, "nila");
	System.out.println(li);
	
	int a =li.size();
	System.out.println(a);
	
	Object b = li.get(2);
	System.out.println(b);
	
	boolean c = li.contains("santhosh");
	System.out.println(c);
	
	Object d = li.remove(3);
	System.out.println(d);
	System.out.println(li);
	System.out.println("-------------------------------");
	
	for(int i=0; i<li.size(); i++) {

		     Object e = li.get(i);
		     System.out.println(e);
	}
	System.out.println("-------------------------------");
	
	for(Object f : li) {
		System.out.println(f);
	}
	List<Integer> p =new ArrayList();
	p.add(10);
	p.add(20);
	p.add(30);
	p.add(40);
	p.add(50);
	
	List<Integer>  r=new LinkedList();
	r.add(40);
	r.add(50);
	r.add(10);
	r.add(20);
	
//	p.addAll(r);
//	System.out.println(p);
//	
	p.retainAll(r);//print duplicate values;
	System.out.println(p);
	
	p.removeAll(r);//print unique values
	//System.out.println(p); 
	p.clear();
	//System.out.println(p);
}
}
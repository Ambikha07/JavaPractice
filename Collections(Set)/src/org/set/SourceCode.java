package org.set;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class SourceCode {
public static void main(String[] args) {
	//set

	// HashSet(c) ---- random order----------one null
	Set s1= new HashSet();
	s1.add(34);
	s1.add(45);
	s1.add(50);
	s1.add(true);
	s1.add('m');
	s1.add(34);
	s1.add(null);
	s1.add(null);
	System.out.println(s1);
	
	// LinkedHashSet(c)------insertion order------one null--first in first out
	Set s2 = new LinkedHashSet();
	s2.add(94);
	s2.add(65);
	s2.add(60);
	s2.add(true);
	s2.add('m');
	s2.add(34);
	s2.add("santhosh");
	s2.add("kumar");
	System.out.println(s2);
int a =s2.size();
System.out.println(a);

//s1.addAll(s2);
//System.out.println(s1);
//s1.retainAll(s2);//       print duplicate value
//System.out.println(s1);
//s1.removeAll(s2);       
//System.out.println(s1);
//s1.clear();
System.out.println(s1);
s1.remove(34);
System.out.println(s1);

	
	
}
}
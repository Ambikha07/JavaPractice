package org.practise;

import java.util.ArrayList;
import java.util.List;

public class ReverseString {
	public static void main(String[] args) {
		String data = "Hello";
		String s = "";
		for(int i=0;i<data.length();i++) {
			s = data.charAt(i)+s;
		}
		System.out.println(s);
  //Count Vowels in a String:
	String num= "Hello World";
	int count = 0;
	for(int i=0;i<num.length();i++) {
		if(num.charAt(i)=='a') {
			count++;
		}
		else if (num.charAt(i)=='e') {
			count++;
		}
		else if (num.charAt(i)=='i') {
			count++;
			}
		else if (num.charAt(i)=='o') {
			count++;
			}
		else if (num.charAt(i)=='u') {
			count++;
			}
		}
	   System.out.println("The number of vowels in the string is:"+count);
		
	   
	   
	   
	   
	   
	   
	   //Check Palindrome
	   String ambi = "Madam";
	   String p ="";
	   for(int i=0;i<ambi.length();i++) {
		   p = ambi.charAt(i)+p;
	   }
	   if (p.equalsIgnoreCase(ambi)) {
			System.out.println("The given string is palindrome");
		} else {
			System.out.println("The given string is not a palindrome");
		}
	   //
	
	
	
	
	
	
	
	
	
	
	
	
	}
	}

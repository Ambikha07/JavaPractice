package org.array;

import java.util.Arrays;

public class Practise {
public static void main(String[] args) {
	int num [] =new int[5];
	num[0]= 5;
	num[1]= 10;
	num[2]= 25;
	num[3]= 30;
	num[4]= 40;
	System.out.println(Arrays.toString(num));
	
	for(int i=0;i<num.length;i++) {
		System.out.println(num[i]); //This method works only for Simple Array
	}
	System.out.println("_______________");
	for(int a:num) {
		System.out.println(a);
	}
}
}

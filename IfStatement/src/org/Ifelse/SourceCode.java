package org.Ifelse;

public class SourceCode {
	
public static void main(String[] args) {
	
//if statement
	int age = 17;//eligibility for voting
	 if (age>18){

		System.out.println("You can vote");

		 }
	 else {
		 System.out.println("You cannot vote");
	 }
	 //AND && blood donation
	 int age1 = 17;
	 int weight1 = 60;
	 //   0          1        =     0
	 //  17>18
	 if(age1>18 && weight1>55) {
		 System.out.println("I can donate blood");
		 
	 }
	 else {
		 System.out.println("I cannot donate blood");
	 }
	 //OR || Gym membership
	 int age2 = 20;
	 int weight2 = 58;
	//     1           1          =    1
	 if(age2>18 || weight2>55 ) {
		 System.out.println("Gym membership activated");
	 }
	 else {
		 System.out.println("Gym membership access denied");
	 }
	 
	 //Else if or ladder if
	 //p-q and r, q-p and r, r
	 int p = 161;   //
	 int q = 151;
	 int r = 171;
	//  1       0   =   0
	 if(p>q && p>r) {
		 System.out.println("p is the tallest");
	 }//      0      0     = 0
	 else if(q>p && q>r) {
		 System.out.println("q is the tallest");
	 }
	 else {
		 System.out.println("r is the tallest");
	 }
	 //switch statement 
	 int num = 2;//declaration
	 switch (num){//variable
	 case 1:{
System.out.println("miranda");
break;
	 }
	 case 2:{
System.out.println("pepsi");
break;
	 }
	 case 3:{
System.out.println("fanta");
break;
	 }
	 default:{
	System.out.println("sevenup");
	 }
	 }
}
}
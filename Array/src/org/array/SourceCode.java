package org.array;
public class SourceCode {
public static void main(String[] args) {
	//2Dimensional Array
//datatype variablename[][] = new datatype[size of the row][size of the coloumn];
	
 int a[][] = new int[4][4];
 a[0][0] = 10;
 a[0][1] = 20;
 a[0][2] = 30;
 a[0][3] = 40;
 
 a[1][0] = 11;
 a[1][1] = 21;
 a[1][2] = 33;
 a[1][3] = 44; 
 
 a[2][0] = 18;
 a[2][1] = 21;
 a[2][2] = 34;
 a[2][3] = 42;
 
 a[3][0] = 14;
 a[3][1] = 28;
 a[3][2] = 39;
 a[3][3] = 49;
 System.out.println("---------------------------------");
 
 //for- index based
 for(int i =0; i<a.length; i++) {
	 for(int j=0; j<a.length; j++) {
		 System.out.println(a[i][j]);
	 }
 }
 System.out.println("--------------------------------------------");
 // for each - variable
 //2  1
for(int []b:a){//to get the entire row, so use[]
//4  3
for(int c:b){
//5
System.out.println(c);
}}
}
}
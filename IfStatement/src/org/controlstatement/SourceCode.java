package org.controlstatement;

public class SourceCode {
	
public static void main(String[] args) {

// 1-initialization 2-condition 3-print out 4 - inc/dec
//           1       2   4
	for(int i = 1; i<=5; i++) {
		System.out.println(i);	//3	//console
	}
	System.out.println("----------------------------");
	//while loop - entry check loop
	int j = 3;//1 

	while(j>1){//2

	System.out.println(j);//3


	j--;//4
	}
	System.out.println("----------------------------");
	
	//Do while Loop - exit check loop
		int k =1; //1
		do{

		System.out.println(k);//2

		k++;//3
		}
		while (k<=4);//4
}
}
//        1      2       3       s4(inc) [for loop]
//i=1     1      1<=5    1       i=2
//        2      2<=5    2       i=3
//        3      3<=5    3       i=4
//        4      4<=5    4       i=5
//        5      5<=5    5       i=6
//        6      6<=6 loop terminate

//       1        2         3          4 [while loop]
//      j=3       3>1       3          2
//       2        2>1       2          1
//       1        1>1  loop terminate


//        1        2          3        4[do while loop]
//       k=1       1          2        2<=4
//       k=2       2          3        3<=4
//       k=3       3          4        4<=4
//       k=4       4          5        5<=4 loop terminate
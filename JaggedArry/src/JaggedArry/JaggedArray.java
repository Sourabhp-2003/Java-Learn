package JaggedArry;

import java.util.Scanner;

public class JaggedArray {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter the 1st dimension length:");
	int [][] arr=new int[sc.nextInt()][];
	
//	  arr[0]=new int[3]; 
//	  arr[1]=new int[4]; 
//	  arr[2]=new int[5]; 
	for (int i=0;i<=arr.length-1;i++) {
		System.out.println("Enter length 2nd dimension for 1st dimension array:"+i);
		arr[i]=new int[sc.nextInt()];
	}
	
	
	for (int i=0;i<=arr.length-1;i++) {
		for (int j=0;j<=arr[i].length-1;j++) {
			System.out.println("Enter the number of offices "+i+" And Employees "+j);
			arr[i][j]=sc.nextInt();
		}
	}
	
	
	System.out.println("The Jagged array contains are:");
	
	
	for (int i=0;i<=arr.length-1;i++) {
		for (int j=0;j<=arr[i].length-1;j++) {
			System.out.print(arr[i][j]+" ");
		}
		System.out.println();
	}
	
}
}

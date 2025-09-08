package Array;

import java.util.Scanner;

public class EmployeeOffice {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number of office and number of employee in each office:");
		String arr[][]=new String[sc.nextInt()][sc.nextInt()];
		
		for (int i=0;i<=arr.length-1;i++) {
			for (int j=0;j<=arr[i].length-1;j++) {
				System.out.println("Enter the names of offices "+i+" And Employees "+j);
				arr[i][j]=sc.next();
			}
		}
		System.out.println("Array contains the employees are:");
		for (int i=0;i<=arr.length-1;i++) {
			for (int j=0;j<=arr[i].length-1;j++) {
				System.out.print(arr[i][j]+" ");
			}
			System.out.println();
		}
	}

}

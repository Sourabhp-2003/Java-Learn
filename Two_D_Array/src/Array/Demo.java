package Array;
//2-D Array with nested for loop.
import java.util.Scanner;

public class Demo {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter the number of classes(i) and students(j):");
	int [][] arr=new int[sc.nextInt()][sc.nextInt()];
	
	for (int i=0;i<=arr.length-1;i++) {
		for (int j=0;j<=arr[i].length-1;j++) {
			System.out.println("Enter the ages of classes "+i+" And students "+j);
			arr[i][j]=sc.nextInt();
		}
	}
	for (int i=0;i<=arr.length-1;i++) {
		for (int j=0;j<=arr.length-1;j++) {
			System.out.print(arr[i][j]+ " ");
		}
		System.out.println();
}
}
}

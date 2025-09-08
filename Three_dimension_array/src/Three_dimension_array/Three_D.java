package Three_dimension_array;
//3-D Array:- Its an Array of arrays of array (or) its an arrays of 2-D Array.
import java.util.Scanner;

public class Three_D {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter the number of schools(i) classes(j) and students(k):");
	int[][][] arr=new int[sc.nextInt()][sc.nextInt()][sc.nextInt()];
	
	for (int i=0;i<=arr.length-1;i++) {
		for (int j=0;j<=arr[i].length-1;j++) {
			for (int k=0;k<=arr[i][j].length-1;k++) {
				System.out.println("Enter the Ages of School "+i+" and class "+j+" and student: "+k);
				arr[i][j][k]=sc.nextInt();
			}
		}
	}
	System.out.println("Array conteains are:");
	for (int i=0;i<=arr.length-1;i++) {
		for (int j=0;j<=arr[i].length-1;j++) {
			for (int k=0;k<=arr[i][j].length-1;k++) {
				System.out.print(arr[i][j][k]+" ");
			}
			System.out.println("--------------------------");
		}
		System.out.println();
	}
	
}
}




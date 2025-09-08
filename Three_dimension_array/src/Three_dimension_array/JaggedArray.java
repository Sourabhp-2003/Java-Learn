package Three_dimension_array;

import java.util.Scanner;

public class JaggedArray {
public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the 1stD length:");
		int[][][] arr=new int[sc.nextInt()][][];
		
//		arr[0]=new int[2][];
//		arr[1]=new int[3][];
//		arr[2]=new int[4][];
		for(int i=0;i<=arr.length-1;i++) {
			System.out.println("Enter the 2 D length for 1 D :");
			arr[i]=new int[sc.nextInt()][];
		}
		
//		arr[0][0]=new int[2];
//		arr[0][1]=new int[3];
//		
//		arr[1][0]=new int[4];
//		arr[1][1]=new int[3];
//		arr[1][2]=new int[2];
//		
//		arr[2][0]=new int[3];
//		arr[2][1]=new int[4];
//		arr[2][2]=new int[4];
//		arr[2][3]=new int[2];
		for(int i=0;i<=arr.length-1;i++) {
			for(int j=0;j<=arr[i].length-1;j++) {
			System.out.println("Enter the 3 D length for 1st D :"+i+" and 2D : "+j);
			arr[i][j]=new int[sc.nextInt()];
		}
		}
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
				System.out.println();
			}
			System.out.println("---------------");
		}
	}
	

}


package RowStarExample;

public class ABCD {
public static void main(String[] args) {
	int n =5;
	char x ='A';
	for (int i=1;i<=n;i++) {
		for (int j=1;j<=i;j++) {
			System.out.print(x);
		}
		x++;
		System.out.println();
	}
	x--;
	x--;
	for (int i=n-1;i>=1;i--) {
		for (int j=1;j<=i;j++) {
			System.out.print(x);
		}
		x--;
		System.out.println();
	}
}
}


//A
//BB
//CCC
//DDDD
//EEEEE
//DDDD
//CCC
//BB
//A








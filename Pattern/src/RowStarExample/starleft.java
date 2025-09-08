package RowStarExample;

public class starleft {
	public static void main(String[] args) {
	int n = 4;
	for (int r = 1; r<=n; r++) {
		for (int sp = n; sp>r; sp--) {//it will print according to row.
			System.out.print(" ");//print in one line.
		}
		for (int c=1;c<=r;c++) {
			System.out.print("*");
		}
		System.out.println();//after printing each row cursur will move to next line.
	}
}
}

//   *
//  **
// ***
//****
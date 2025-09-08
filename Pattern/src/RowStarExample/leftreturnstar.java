package RowStarExample;

public class leftreturnstar {
	public static void main(String[] args) {
		int n = 4;
		//nested loops for-inside-for-loop.
		for (int r = 1; r<=n; r++) {
			for (int sp = n; sp>=n-r+2; sp--) {//it will print according to row.
				System.out.print(" ");//print in one line.
			}
			for (int c=1;c<=n;c++) {
				System.out.print("*");
			}
			System.out.println();//after printing each row cursur will move to next line.
		}
	}
}

//****
// ****
//  ****
//   ****
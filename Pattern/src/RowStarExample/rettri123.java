package RowStarExample;

public class rettri123 {
	public static void main(String[] args) {
		int n = 5;
		for (int r = 1; r<=n; r++) {
			for (int c = 5; c>=r; c--) {//c will move in each row by the no of r.
				System.out.print(c);//print in one line.
			}
			System.out.println();
	}
	}
}

//54321
//5432
//543
//54
//5
package RowStarExample;

public class returntri123 {
	public static void main(String[] args) {
		int n = 5;
		for (int r = 1; r<=n; r++) {
			for (int c = 5; c>=r; c--) {//c will move in each row by the no of r.
				System.out.print(r);//print in one line.
			}
			System.out.println();
	}
	}
}

//11111
//2222
//333
//44
//5
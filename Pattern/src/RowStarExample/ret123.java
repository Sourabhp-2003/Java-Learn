package RowStarExample;

public class ret123 {
	public static void main(String[] args) {
		int n = 5;
		for (int r = 1; r<=n; r++) {
			for (int c = 1; c<=n-r+1; c++) {//c will move in each row by the no of r.
				System.out.print(c);//print in one line.
			}
			System.out.println();
	}
	}
}

//12345
//1234
//123
//12
//1
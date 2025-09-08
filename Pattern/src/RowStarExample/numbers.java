package RowStarExample;

public class numbers {
public static void main(String[] args) {
	int n = 4;
	for (int r=1;r<n;r++) {
		for (int c=1;c<n;c++) {
			System.out.print(r);
		}
		System.out.println();
	}
}
}

//111
//222
//333

/*r will control the number of rows to be print example n < 4
so 
1
2
3*/

/*c will control each row by given in condition ex: c < 4
 so 
 111
 222
 333
 Bcz we told their to print r means in which row control will move that row value should be printed.*/ 

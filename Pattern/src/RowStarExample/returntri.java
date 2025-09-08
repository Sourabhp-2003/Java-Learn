package RowStarExample;

public class returntri {
public static void main(String[] args) {
	int n = 5;
	for (int r = 1; r<=n; r++) {
		for (int c = 5; c>=r; c--) {//c will move in each row by the no of r.
			System.out.print("*");//print in one line.
		}
		System.out.println();
}
}
}

//*****
//****
//***
//**
//*
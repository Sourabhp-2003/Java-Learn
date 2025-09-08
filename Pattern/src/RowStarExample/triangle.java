package RowStarExample;

public class triangle {
	public static void main(String[] args) {
	int n = 5;
	for (int r = 1; r<=n; r++) {
		for (int c = 1; c<=r; c++) {//c will move in each row by the no of r.
			System.out.print("*");//print in one line.
		}
		System.out.println();//after printing each row cursur will move to next line.
	}

}
}

//*
//**
//***
//****
//*****
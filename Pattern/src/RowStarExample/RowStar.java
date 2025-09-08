package RowStarExample;

import java.util.Scanner;

public class RowStar {
public static void main(String[] args) {
	Scanner Scan = new Scanner(System.in);
	System.out.println("Enter n value:");
	int n = Scan.nextInt();
	for (int row=1; row<=n;row++) {
		System.out.println("*");
	}
}
}

//*
//*
//*
//*
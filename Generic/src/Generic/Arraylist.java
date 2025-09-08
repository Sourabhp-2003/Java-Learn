package Generic;

import java.util.ArrayList;

public class Arraylist {
public static void main(String[] args) {
	ArrayList<Integer> al = new ArrayList<Integer>();
	al.add(100);
	al.add(200);
	al.add(300);
	al.add(400);
	//al.add("raja");Not Allowed.
	System.out.println(al);
	
	ArrayList<String> al1=new ArrayList<String>();
	al1.add("Raja");
	al1.add("Rama");
	//al1.add(100);Not Allowed.
	System.out.println(al1);
}
}

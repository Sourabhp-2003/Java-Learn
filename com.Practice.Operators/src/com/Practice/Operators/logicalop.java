package com.Practice.Operators;

public class logicalop {
public static void main(String[] args) {
	var isweekend = true;
	var isHoliday = false;
	
	var canRelax = isweekend || isHoliday;
	var canotRelax = isweekend && isHoliday;
	
	System.out.println("Can I relax today?" + canRelax); 
	System.out.println("================================");
	System.out.println("Can I relax today?" + canotRelax);
}
}

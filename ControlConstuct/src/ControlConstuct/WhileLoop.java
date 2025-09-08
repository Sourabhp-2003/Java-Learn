package ControlConstuct;

/*A while loop is your choice when you don't know 
 * how many times you need to repeat an action-you
 *  just know you need to repeat as long as a condition
 *   is true.*/

public class WhileLoop {
	public static void main(String[] args) {	
int i = 1;
while(i<=10) {//condition
	System.out.println(i);
	i++;
}
}
}

/*The for loop is used when the number of
iterations is known in advance, the while loop is used 
when the condition determines the iteration, and the
do-while loop runs the code at least once before checking
the condition.*/

//int number = 5;
//int factorial = 1;
//while (number > 0) {
//factorial *= number;
//number--;
//}
//System.out.println("Factorial: + factorial);
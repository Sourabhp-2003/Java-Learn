package ControlConstuct;
/*The do-while loop is similar to the while loop but
 *  has one key difference: it guarantees the code runs 
 *  at least once. This is great for scenarios where an 
 *  action must happen at least once before the condition
 *   is even checked.*/

public class DoWhileLoop {
public static void main(String[] args) {
	int i = 1;
	do {
		System.out.println(i);//once it will run then check the condition.
		i++;
	} while(i<=10);//condition
}
}

/*The for loop is used when the number of
iterations is known in advance, the while loop is used 
when the condition determines the iteration, and the
do-while loop runs the code at least once before checking
the condition.*/

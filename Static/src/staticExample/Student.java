package staticExample;

public class Student {
String name;
int age;
static int fees;//static variable.
//Any variable that is common to all the object of class that variable make it static.

static {//static block
	fees = 25000;/*i have made this is static bcz 
	fees is same for every student so writing it
	every time it will cause more memory so by
	 making it static we can access it unlimited time 
	 and we can save the memory.*/
}
public void learn() {
	System.out.println(name+" "+age+" "+fees);
}

}

//What Is Main Method?
/*Ans:=Main Method Syntax is
public static void main(String[] args)
It is a Entry point to start a Java Program
main methos is a public access modifier so it can be access by Jvm(anywhere)
main methos is a static bcz jvm can call without creating Object
main methos is void bcz jvm is not accepting Anything from main.
main is the name of the method And String of Args is
 it is Mechanism to accept command line arguments*/ 




package MainMethod;

public class Demo {
public static void main(String[] args) {
	System.out.print("[");
	for (int i=0;i<=args.length-1;i++) {
		System.out.print(args[i]+" ");
		if (i!=args.length-1) {
		System.out.print(" | ");
		}
	}
	System.out.println("]");
}
}

//Make Run as Run Configuration and in argument give the Parameters and Apply and Run.
//[Kodnest  | Technology  | Pvt  | Ltd ]
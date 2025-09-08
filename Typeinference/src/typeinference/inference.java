package typeinference;

public class inference {
public static void main(String[] args) {
	   var number = 10;            // int
       var name = "Sourabh";       // String
       var price = 99.99;          // double

       System.out.println("number: " + number + " (type: " + ((Object)number).getClass().getSimpleName() + ")");
       System.out.println("name: " + name + " (type: " + name.getClass().getSimpleName() + ")");
       System.out.println("price: " + price + " (type: " + ((Object)price).getClass().getSimpleName() + ")");
	    }
}
//var can be used only local variables.
package WrapperClass;
//In Java, wrapper classes are used to wrap primitive data types (like int, char, double) into objects.
public class WrapperExample {
    public static void main(String[] args) {
        int a = 10;

        // Manual boxing (primitive to object)
        Integer obj = Integer.valueOf(a);

        // Auto-boxing (Java automatically converts)
        Integer autoObj = a;

        // Unboxing (object to primitive)
        int b = obj.intValue();

        // Auto-unboxing
        int c = autoObj;

        System.out.println("Original: " + a);
        System.out.println("Boxed: " + obj);
        System.out.println("Auto Boxed: " + autoObj);
        System.out.println("Unboxed: " + b);
        System.out.println("Auto Unboxed: " + c);
    }
}


//Boxing = Primitive → Object

//Unboxing = Object → Primitive

//Autoboxing = Java automatically boxes

//Auto-unboxing = Java automatically unboxes

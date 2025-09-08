package exception_handling;
//Parent class
class Parent {
 // This method declares that it throws IOException
 public void display() throws java.io.IOException {
     System.out.println("Parent display method");
 }
}

//Child class
class Child extends Parent {
 // Overriding method can throw FileNotFoundException (subclass of IOException)
 @Override
 public void display() throws java.io.FileNotFoundException {
     System.out.println("Child display method");
 }
}

public class example {
 public static void main(String[] args) {
     Parent obj = new Child();
     try {
         obj.display();
     } catch (java.io.IOException e) {
         System.out.println("Exception caught: " + e);
         e.printStackTrace();//gives detailed information
     }
 }
}
//printStackTrace() will gives like below information.
//java.lang.ArrayIndexOutOfBoundsException: Index 5 out of bounds for length 3
//at PrintStackTraceExample.main(PrintStackTraceExample.java:6)
package exception_handling;

public class exceptions {
    public static void main(String[] args) {
        try {
            int[] numbers = {1, 2, 3};
            System.out.println(numbers[5]); // This will throw ArrayIndexOutOfBoundsException
        } catch (ArrayIndexOutOfBoundsException e) {//we can have multiple cqatch block for to handle different different exceptions.
            System.out.println("Error: Array index is out of bounds.");
        } finally {
            System.out.println("This block is always executed.");
        }
        System.out.println("Program continues after exception handling.");
    }
}



//Questions
//What is exception handling in Java? Why is it important?
//
//What is the difference between checked and unchecked exceptions?
//
//What is the purpose of try, catch, and finally?
//
//What happens if an exception is not handled?
//
//Explain common exceptions like NullPointerException, ArrayIndexOutOfBoundsException.
//
//What is the difference between throw and throws?
//
//Can you have multiple catch blocks?
//
//What is the hierarchy of exceptions in Java?
//
//How can you create your own custom exception class?
//
//Why is exception handling better than error codes?
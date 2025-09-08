package exception_handling;

public class throwAndthrows {
public void check(int age) throws Exception {
    if(age < 18) {
        throw new Exception("Age is less than 18");
    }
}
}
//custom exception.
//extends exception
class MyException extends Exception {
    public MyException(String message) {
        super(message);
    }
}

//throws :used bcz to declare method may throw exceptions in its signature.
//throw : used explicitly inside the method to throw exceptions.
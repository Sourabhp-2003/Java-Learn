package Datatypes;

public class Non_premetiveData {
	    public static void main(String[] args) {
	        // String (non-primitive)
	        String name = "Sourabh";

	        // Array (non-primitive)
	        int[] numbers = {1, 2, 3};

	        // Class (non-primitive)
	        Student s = new Student("Rahul");

	        System.out.println(name);
	        System.out.println(numbers[0]);
	        s.show();
	    }
	}

	class Student {
	    String name;

	    Student(String name) {
	        this.name = name;
	    }

	    void show() {
	        System.out.println("Student name: " + name);
	    }
	}



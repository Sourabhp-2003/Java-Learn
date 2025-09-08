package serilization_Deserilization;


import java.io.Serializable;

//This class can be serialized because it implements Serializable
class Student implements Serializable {
 private static final long serialVersionUID = 1L; // Recommended for versioning

 String name;
 int age;

 public Student(String name, int age) {
     this.name = name;
     this.age = age;
 }

 public String toString() {
     return "Student{name='" + name + "', age=" + age + "}";
 }
}

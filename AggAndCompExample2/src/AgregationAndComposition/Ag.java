package AgregationAndComposition;

public class Ag {//Agregationexample

}
class Department {
    String name;
}

class Student {
    Department dept; // Aggregation
}
//Has-A relationship.
//Even if Student is deleted, Department can still exist.
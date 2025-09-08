package AgregationAndComposition;

public class CompositionEX {


class Heart {//Composition example
}

class Human {
    private final Heart heart = new Heart(); // Composition
}

}
//If Human is destroyed, Heart is also destroyed.
//Strong Has-A relationship.
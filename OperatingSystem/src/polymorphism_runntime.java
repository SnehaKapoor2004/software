class Bird {
    void fly() {
        System.out.println("Bird flies");
    }
}

class Sparrow extends Bird {
    @Override
    void fly() {
        super.fly();
        System.out.println("Sparrow is flying");
    }
}

public class polymorphism_runntime {
    public static void main(String[] args) {

        Bird b = new Sparrow();

        b.fly();
    }
}
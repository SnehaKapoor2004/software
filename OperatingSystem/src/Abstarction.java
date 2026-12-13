abstract class Vechile{
    abstract void Engine();
    void color() {
        System.out.println("Black color");
    }
}
class Car extends Vechile{

    @Override
    void Engine() {
        System.out.println("Engine is good");
    }
}
public class Abstarction {
    public static void main(String[] args) {
        Car c = new Car();
        c.Engine();
        c.color();
    }
}

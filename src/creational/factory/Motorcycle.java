package creational.factory;

public class Motorcycle implements Vehicle {
    @Override
    public void drive() {
        System.out.println("Motosiklet sürülüyor 🏍️");
    }

    @Override
    public String getType() {
        return "Motorcycle";
    }
}


package creational.factory;

public class Truck implements Vehicle {
    @Override
    public void drive() {
        System.out.println("Kamyon sürülüyor 🚚");
    }

    @Override
    public String getType() {
        return "Truck";
    }
}


package creational.factory;

public class Car implements Vehicle {
    @Override
    public void drive() {
        System.out.println("Araba sürülüyor 🚗");
    }

    @Override
    public String getType() {
        return "Car";
    }
}


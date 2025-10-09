package structural.decorator;

/**
 * Concrete Component
 * Basit kahve
 */
public class SimpleCoffee implements Coffee {
    @Override
    public String getDescription() {
        return "Sade Kahve";
    }

    @Override
    public double getCost() {
        return 10.0;
    }
}


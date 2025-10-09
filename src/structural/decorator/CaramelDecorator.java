package structural.decorator;

/**
 * Concrete Decorator
 */
public class CaramelDecorator extends CoffeeDecorator {
    public CaramelDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public String getDescription() {
        return decoratedCoffee.getDescription() + " + Karamel";
    }

    @Override
    public double getCost() {
        return decoratedCoffee.getCost() + 4.0;
    }
}


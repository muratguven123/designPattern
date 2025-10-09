package structural.bridge;

/**
 * Refined Abstraction
 */
public class Circle extends Shape {
    private int radius;

    public Circle(Color color, int radius) {
        super(color);
        this.radius = radius;
    }

    @Override
    public void draw() {
        System.out.print("Daire çiziliyor (yarıçap: " + radius + ") - ");
        color.applyColor();
        System.out.println();
    }
}


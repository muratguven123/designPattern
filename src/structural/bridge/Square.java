package structural.bridge;

/**
 * Refined Abstraction
 */
public class Square extends Shape {
    private int side;

    public Square(Color color, int side) {
        super(color);
        this.side = side;
    }

    @Override
    public void draw() {
        System.out.print("Kare çiziliyor (kenar: " + side + ") - ");
        color.applyColor();
        System.out.println();
    }
}


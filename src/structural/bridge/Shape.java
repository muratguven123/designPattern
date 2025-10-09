package structural.bridge;

/**
 * Abstraction
 * Şekil soyut sınıfı
 */
public abstract class Shape {
    protected Color color;

    public Shape(Color color) {
        this.color = color;
    }

    abstract public void draw();
}


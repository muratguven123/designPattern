package structural.flyweight;

/**
 * Concrete Flyweight
 * Renk paylaşılan durum (intrinsic state)
 * Pozisyon ve yarıçap paylaşılmayan durum (extrinsic state)
 */
public class Circle implements Shape {
    private String color; // Intrinsic state - paylaşılan

    public Circle(String color) {
        this.color = color;
        System.out.println("Yeni " + color + " renkli daire oluşturuldu");
    }

    @Override
    public void draw(int x, int y, int radius) {
        System.out.println("Daire çiziliyor [Renk: " + color +
                         ", X: " + x + ", Y: " + y + ", Yarıçap: " + radius + "]");
    }
}


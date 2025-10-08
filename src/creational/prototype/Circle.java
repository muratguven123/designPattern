package creational.prototype;

public class Circle implements Shape {
    private int radius;
    private String color;

    public Circle(int radius, String color) {
        this.radius = radius;
        this.color = color;
        System.out.println("Yeni Circle objesi oluşturuldu!");
    }

    // Copy constructor
    private Circle(Circle source) {
        this.radius = source.radius;
        this.color = source.color;
        System.out.println("Circle kopyalandı!");
    }

    @Override
    public Shape clone() {
        return new Circle(this);
    }

    @Override
    public void draw() {
        System.out.println("Yarıçapı " + radius + " ve rengi " + color + " olan daire çizildi ⭕");
    }

    @Override
    public String getType() {
        return "Circle";
    }

    public void setRadius(int radius) {
        this.radius = radius;
    }

    public void setColor(String color) {
        this.color = color;
    }
}


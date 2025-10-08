package creational.prototype;

public class Rectangle implements Shape {
    private int width;
    private int height;
    private String color;

    public Rectangle(int width, int height, String color) {
        this.width = width;
        this.height = height;
        this.color = color;
        System.out.println("Yeni Rectangle objesi oluşturuldu!");
    }

    // Copy constructor
    private Rectangle(Rectangle source) {
        this.width = source.width;
        this.height = source.height;
        this.color = source.color;
        System.out.println("Rectangle kopyalandı!");
    }

    @Override
    public Shape clone() {
        return new Rectangle(this);
    }

    @Override
    public void draw() {
        System.out.println(width + "x" + height + " boyutlarında ve " + color + " renkli dikdörtgen çizildi ▭");
    }

    @Override
    public String getType() {
        return "Rectangle";
    }

    public void setWidth(int width) {
        this.width = width;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public void setColor(String color) {
        this.color = color;
    }
}


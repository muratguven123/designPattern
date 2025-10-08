package creational.prototype;

/**
 * Prototype Pattern - Prototype Interface
 * Nesnelerin kopyalarının oluşturulmasını sağlar
 */
public interface Shape extends Cloneable {
    Shape clone();
    void draw();
    String getType();
}


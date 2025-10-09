package structural.flyweight;

import java.awt.*;
import java.util.HashMap;
import java.util.Map;

/**
 * Flyweight Factory
 * Şekilleri oluşturur ve yönetir
 */
public class ShapeFactory {
    private static final Map<String, Shape> circleMap = new HashMap<>();

    public Shape getCircle(String color) {
        Circle circle = (Circle) circleMap.get(color);

        if (circle == null) {
            circle = new Circle(color);
            circleMap.put(color, circle);
        }

        return circle;
    }

    public int getTotalShapes() {
        return circleMap.size();
    }
}



package structural.bridge;

/**
 * Concrete Implementor
 */
public class RedColor implements Color {
    @Override
    public void applyColor() {
        System.out.print("Kırmızı renk uygulandı");
    }
}


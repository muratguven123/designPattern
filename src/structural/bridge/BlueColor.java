package structural.bridge;

/**
 * Concrete Implementor
 */
public class BlueColor implements Color {
    @Override
    public void applyColor() {
        System.out.print("Mavi renk uygulandı");
    }
}


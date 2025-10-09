package structural.facade;

/**
 * Subsystem Class
 */
public class Lights {
    public void dim(int level) {
        System.out.println("💡 Işıklar kısıldı: %" + level);
    }

    public void on() {
        System.out.println("💡 Işıklar açıldı");
    }
}


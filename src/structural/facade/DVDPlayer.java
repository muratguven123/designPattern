package structural.facade;

/**
 * Subsystem Class
 */
public class DVDPlayer {
    public void on() {
        System.out.println("💿 DVD Player açıldı");
    }

    public void play(String movie) {
        System.out.println("💿 Film oynatılıyor: " + movie);
    }

    public void stop() {
        System.out.println("💿 Film durduruldu");
    }

    public void off() {
        System.out.println("💿 DVD Player kapatıldı");
    }
}


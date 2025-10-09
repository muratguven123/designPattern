package structural.facade;
/** * Subsystem Class
 */


public class Amplifier {
    public void on() {
        System.out.println("🔊 Amplifikatör açıldı");
    }

    public void setVolume(int level) {
        System.out.println("🔊 Ses seviyesi: " + level);
    }

    public void off() {
        System.out.println("🔊 Amplifikatör kapatıldı");
    }
}

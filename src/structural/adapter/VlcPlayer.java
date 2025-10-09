package structural.adapter;

/**
 * Concrete Adaptee
 */
public class VlcPlayer implements AdvancedMediaPlayer {
    @Override
    public void playVlc(String fileName) {
        System.out.println("VLC ile oynatılıyor: " + fileName);
    }

    @Override
    public void playMp4(String fileName) {
        // VLC Player MP4 oynatamaz
    }
}


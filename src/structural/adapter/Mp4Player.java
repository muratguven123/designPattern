package structural.adapter;

/**
 * Concrete Adaptee
 */
public class Mp4Player implements AdvancedMediaPlayer {
    @Override
    public void playVlc(String fileName) {
        // MP4 Player VLC oynatamaz
    }

    @Override
    public void playMp4(String fileName) {
        System.out.println("MP4 ile oynatılıyor: " + fileName);
    }
}


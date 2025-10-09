package structural.adapter;

/**
 * Target Interface
 * Medya oynatıcı arayüzü
 */
public interface MediaPlayer {
    void play(String audioType, String fileName);
}
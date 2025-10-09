package structural.adapter;

/**
 * Adaptee Interface
 * Gelişmiş medya oynatıcı arayüzü
 */
public interface AdvancedMediaPlayer {
    void playVlc(String fileName);
    void playMp4(String fileName);
}


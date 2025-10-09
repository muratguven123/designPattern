package structural.adapter;

/**
 * Concrete Target
 * Sadece MP3 çalabilen eski oynatıcı
 */
public class MP3Player implements MediaPlayer {
    @Override
    public void play(String audioType, String fileName) {
        if (audioType.equalsIgnoreCase("mp3")) {
            System.out.println("MP3 ile oynatılıyor: " + fileName);
        } else {
            System.out.println("Geçersiz format. Sadece MP3 destekleniyor.");
        }
    }
}


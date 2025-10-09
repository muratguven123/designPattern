package structural.proxy;

/**
 * Real Subject
 * Gerçek resim sınıfı - disk'ten yükleme yapar
 */
public class RealImage implements Image {
    private String fileName;

    public RealImage(String fileName) {
        this.fileName = fileName;
        loadFromDisk();
    }

    private void loadFromDisk() {
        System.out.println("💾 Disk'ten yükleniyor: " + fileName);
    }

    @Override
    public void display() {
        System.out.println("🖼️ Görüntüleniyor: " + fileName);
    }
}


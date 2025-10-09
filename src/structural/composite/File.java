package structural.composite;

/**
 * Leaf
 * Dosya sınıfı
 */
public class File implements FileComponent {
    private String name;
    private int size;

    public File(String name, int size) {
        this.name = name;
        this.size = size;
    }

    @Override
    public void showDetails() {
        System.out.println("  📄 Dosya: " + name + " (" + size + " KB)");
    }

    @Override
    public int getSize() {
        return size;
    }
}


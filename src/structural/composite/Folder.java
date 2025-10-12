package structural.composite;

import java.util.ArrayList;
import java.util.List;

/**
 * Composite (Bileşik Sınıf)
 * Klasör sınıfı - içinde dosya ve klasörler bulunabilir
 *
 * Composite Pattern'da Composite, çocuğu olan nesneleri temsil eder.
 * Bir klasör içinde hem dosyalar hem de başka klasörler bulunabilir.
 * Bu sayede ağaç yapısı (tree structure) oluşturulur.
 *
 * Önemli: Composite sınıfı, Leaf sınıfları ile aynı interface'i implement eder,
 * böylece ikisi de aynı şekilde kullanılabilir (Uniform Interface).
 */
public class Folder implements FileComponent {
    private String name;
    private List<FileComponent> children = new ArrayList<>();
    private String owner;
    private boolean readPermission;
    private boolean writePermission;

    public Folder(String name) {
        this.name = name;
        this.owner = "User";
        this.readPermission = true;
        this.writePermission = true;
    }

    public Folder(String name, String owner, boolean read, boolean write) {
        this.name = name;
        this.owner = owner;
        this.readPermission = read;
        this.writePermission = write;
    }

    /**
     * Klasöre yeni bir bileşen (dosya veya klasör) ekler
     * Bu metod sayesinde ağaç yapısı oluşturulur
     */
    public void add(FileComponent component) {
        if (writePermission) {
            children.add(component);
            System.out.println("  ✅ " + component.getName() + " eklendi -> " + this.name);
        } else {
            System.out.println("  ❌ Yazma izni yok! " + component.getName() + " eklenemedi.");
        }
    }

    /**
     * Klasörden bir bileşeni çıkarır
     */
    public void remove(FileComponent component) {
        if (writePermission) {
            children.remove(component);
            System.out.println("  ✅ " + component.getName() + " silindi <- " + this.name);
        } else {
            System.out.println("  ❌ Yazma izni yok! " + component.getName() + " silinemedi.");
        }
    }

    /**
     * Klasördeki tüm bileşenleri döndürür
     */
    public List<FileComponent> getChildren() {
        return new ArrayList<>(children);
    }

    /**
     * Klasörde kaç bileşen var?
     */
    public int getChildCount() {
        return children.size();
    }

    @Override
    public void showDetails() {
        System.out.println("📁 Klasör: " + name +
                          " | İçerik sayısı: " + children.size() +
                          " | Sahip: " + owner +
                          " | Yetkiler: " + getPermissionString());

        // Recursive olarak tüm çocukları göster
        // Her bir çocuk kendi showDetails metodunu çağırır
        for (FileComponent component : children) {
            component.showDetails();
        }
    }

    @Override
    public void showDetailsWithIndent(String indent) {
        System.out.println(indent + "📁 " + name + "/");

        // Her bir çocuk için girinti artır
        for (int i = 0; i < children.size(); i++) {
            FileComponent component = children.get(i);
            component.showDetailsWithIndent(indent + "    ");
        }
    }

    @Override
    public int getSize() {
        int totalSize = 0;

        // Recursive olarak tüm çocukların boyutlarını topla
        // Bu Composite Pattern'ın gücüdür:
        // Bir klasörün boyutu, içindeki tüm elemanların toplam boyutudur
        for (FileComponent component : children) {
            totalSize += component.getSize();
        }

        return totalSize;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public FileComponent find(String searchName) {
        // Önce kendi adını kontrol et
        if (this.name.equalsIgnoreCase(searchName)) {
            return this;
        }

        // Bulunamazsa çocuklarda ara (Recursive arama)
        for (FileComponent component : children) {
            FileComponent found = component.find(searchName);
            if (found != null) {
                return found;
            }
        }

        return null;
    }

    @Override
    public String getType() {
        return "FOLDER";
    }

    @Override
    public boolean hasPermission(String permission) {
        switch (permission.toLowerCase()) {
            case "read":
                return readPermission;
            case "write":
                return writePermission;
            default:
                return false;
        }
    }

    private String getPermissionString() {
        StringBuilder permissions = new StringBuilder();
        permissions.append(readPermission ? "R" : "-");
        permissions.append(writePermission ? "W" : "-");
        return permissions.toString();
    }

    /**
     * Klasördeki dosya ve klasör sayısını detaylı gösterir
     */
    public void showStatistics() {
        int fileCount = 0;
        int folderCount = 0;

        for (FileComponent component : children) {
            if (component.getType().equals("FILE")) {
                fileCount++;
            } else {
                folderCount++;
            }
        }

        System.out.println("📊 " + name + " İstatistikleri:");
        System.out.println("    📄 Dosya sayısı: " + fileCount);
        System.out.println("    📁 Klasör sayısı: " + folderCount);
        System.out.println("    💾 Toplam boyut: " + getSize() + " KB");
    }

    /**
     * Belirli bir uzantıya sahip tüm dosyaları bulur
     */
    public List<FileComponent> findByExtension(String extension) {
        List<FileComponent> results = new ArrayList<>();

        for (FileComponent component : children) {
            if (component.getType().equals("FILE") &&
                component.getName().toLowerCase().endsWith("." + extension.toLowerCase())) {
                results.add(component);
            } else if (component.getType().equals("FOLDER")) {
                // Recursive olarak alt klasörlerde de ara
                results.addAll(((Folder) component).findByExtension(extension));
            }
        }

        return results;
    }
}

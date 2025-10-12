package structural.composite;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Leaf (Yaprak Sınıf)
 * Dosya sınıfı - Alt elemanı olmayan son düğüm
 *
 * Composite Pattern'da Leaf, çocuğu olmayan nesneleri temsil eder.
 * Dosya sisteminde bir dosya, içinde başka dosya veya klasör barındıramaz.
 */
public class File implements FileComponent {
    private final String name;
    private final int size;
    private String extension;
    private LocalDateTime createdDate;
    private String owner;
    private boolean readPermission;
    private boolean writePermission;

    public File(String name, int size) {
        this.name = name;
        this.size = size;
        this.extension = extractExtension(name);
        this.createdDate = LocalDateTime.now();
        this.owner = "User";
        this.readPermission = true;
        this.writePermission = true;
    }

    public File(String name, int size, String owner, boolean read, boolean write) {
        this.name = name;
        this.size = size;
        this.extension = extractExtension(name);
        this.createdDate = LocalDateTime.now();
        this.owner = owner;
        this.readPermission = read;
        this.writePermission = write;
    }

    private String extractExtension(String fileName) {
        int lastDot = fileName.lastIndexOf('.');
        if (lastDot > 0 && lastDot < fileName.length() - 1) {
            return fileName.substring(lastDot + 1);
        }
        return "unknown";
    }

    @Override
    public void showDetails() {
        String icon = getFileIcon();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        System.out.println("  " + icon + " Dosya: " + name +
                          " | Boyut: " + size + " KB" +
                          " | Oluşturma: " + createdDate.format(formatter) +
                          " | Sahip: " + owner +
                          " | Yetkiler: " + getPermissionString());
    }

    @Override
    public void showDetailsWithIndent(String indent) {
        String icon = getFileIcon();
        System.out.println(indent + "├── " + icon + " " + name + " (" + size + " KB)");
    }

    @Override
    public int getSize() {
        return size;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public FileComponent find(String searchName) {
        if (this.name.equalsIgnoreCase(searchName)) {
            return this;
        }
        return null;
    }

    @Override
    public String getType() {
        return "FILE";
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

    private String getFileIcon() {
        switch (extension.toLowerCase()) {
            case "txt":
            case "doc":
            case "docx":
            case "pdf":
                return "📄";
            case "jpg":
            case "jpeg":
            case "png":
            case "gif":
                return "🖼️";
            case "mp4":
            case "avi":
            case "mkv":
                return "🎥";
            case "mp3":
            case "wav":
            case "flac":
                return "🎵";
            case "zip":
            case "rar":
            case "7z":
                return "📦";
            case "java":
            case "py":
            case "js":
            case "cpp":
                return "💻";
            default:
                return "📄";
        }
    }

    private String getPermissionString() {
        StringBuilder permissions = new StringBuilder();
        permissions.append(readPermission ? "R" : "-");
        permissions.append(writePermission ? "W" : "-");
        return permissions.toString();
    }

    /**
     * Dosya içeriğini gösterir (simülasyon)
     */
    public void readContent() {
        if (readPermission) {
            System.out.println("    📖 " + name + " dosyası okunuyor...");
        } else {
            System.out.println("    ❌ Okuma izni yok!");
        }
    }

    /**
     * Dosyaya yazma yapar (simülasyon)
     */
    public void writeContent(String content) {
        if (writePermission) {
            System.out.println("    ✏️ " + name + " dosyasına yazılıyor: " + content);
        } else {
            System.out.println("    ❌ Yazma izni yok!");
        }
    }
}

package structural.composite;

/**
 * Component Interface
 * Dosya sistemi bileşeni arayüzü
 *
 * Composite Pattern'da tüm nesnelerin (hem Leaf hem de Composite)
 * uygulaması gereken ortak interface
 */
public interface FileComponent {
    /**
     * Bileşenin detaylarını gösterir
     */
    void showDetails();

    /**
     * Bileşenin toplam boyutunu döndürür
     */
    int getSize();

    /**
     * Bileşenin adını döndürür
     */
    String getName();

    /**
     * Hiyerarşik yapıyı girinti ile gösterir
     */
    void showDetailsWithIndent(String indent);

    /**
     * İsme göre bileşen arar
     */
    FileComponent find(String name);

    /**
     * Bileşenin türünü döndürür (Dosya/Klasör)
     */
    String getType();

    /**
     * Yetki kontrolü yapar
     */
    boolean hasPermission(String permission);
}

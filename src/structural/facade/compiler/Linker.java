package structural.facade.compiler;

/**
 * Subsystem 5: Linker (Baglayici)
 * Object dosyalarini birlestirir ve calistirilabilir dosya olusturur
 */
public class Linker {

    public void link() {
        System.out.println("  [LINKER] Calisiyor...");
        System.out.println("     - Object file'lar birlestiriliyor");
        System.out.println("     - External library'ler baglaniyor");
        System.out.println("     - Symbol resolution yapiliyor");
        System.out.println("     - Relocation uygulanıyor");

        // Simulasyon
        simulateProcessing(1000);

        System.out.println("     [OK] Linking tamamlandi\n");
    }

    public void createExecutable(String outputName) {
        System.out.println("  [LINKER] Executable olusturuluyor...");
        System.out.println("     - Output: " + outputName);
        simulateProcessing(500);
        System.out.println("     [OK] " + outputName + " basariyla olusturuldu\n");
    }

    private void simulateProcessing(int ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

package structural.facade.compiler;

/**
 * Subsystem 6: Error Handler (Hata Yoneticisi)
 * Derleme surecindeki hatalari ve uyarilari yonetir
 */
public class ErrorHandler {
    private int errorCount = 0;
    private int warningCount = 0;

    public void initialize() {
        System.out.println("  [ERROR HANDLER] Baslatiliyor...");
        errorCount = 0;
        warningCount = 0;
        System.out.println("     [OK] Hata yoneticisi hazir\n");
    }

    public void checkForErrors() {
        System.out.println("  [ERROR HANDLER] Hata raporu olusturuluyor...");
        simulateProcessing(300);
        System.out.println("     [INFO] Errors: " + errorCount);
        System.out.println("     [INFO] Warnings: " + warningCount);
        System.out.println("     [OK] Hata kontrolu tamamlandi\n");
    }

    public void generateReport() {
        System.out.println("  [ERROR HANDLER] Detayli rapor:");
        System.out.println("     - Toplam satir sayisi: 156");
        System.out.println("     - Basariyla derlenen: 156");
        System.out.println("     - Hata sayisi: " + errorCount);
        System.out.println("     - Uyari sayisi: " + warningCount);
        System.out.println("     [OK] Derleme basarili!\n");
    }

    private void simulateProcessing(int ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

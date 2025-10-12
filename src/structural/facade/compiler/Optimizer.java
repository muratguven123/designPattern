package structural.facade.compiler;

/**
 * Subsystem 3: Optimizer (Optimizasyon)
 * Kodu optimize eder, gereksiz islemleri kaldirir
 */
public class Optimizer {

    public void optimize() {
        System.out.println("  [OPTIMIZER] Calisiyor...");
        System.out.println("     - Dead code elimination yapiliyor");
        System.out.println("     - Constant folding uygulanıyor");
        System.out.println("     - Loop optimization yapiliyor");

        // Simulasyon
        simulateProcessing(1200);

        System.out.println("     [OK] Kod %32 optimize edildi");
        System.out.println("     [OK] Optimization tamamlandi\n");
    }

    public void performInlining() {
        System.out.println("  [OPTIMIZER] Function inlining yapiliyor...");
        simulateProcessing(500);
        System.out.println("     [OK] 3 fonksiyon inline edildi\n");
    }

    public void removeUnusedCode() {
        System.out.println("  [OPTIMIZER] Kullanilmayan kod temizleniyor...");
        simulateProcessing(400);
        System.out.println("     [OK] 12 satir gereksiz kod silindi\n");
    }

    private void simulateProcessing(int ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

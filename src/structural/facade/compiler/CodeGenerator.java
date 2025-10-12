package structural.facade.compiler;

/**
 * Subsystem 4: Code Generator (Kod Uretici)
 * Optimized AST'den hedef makine kodunu uretir
 */
public class CodeGenerator {

    public void generateCode() {
        System.out.println("  [CODE GENERATOR] Calisiyor...");
        System.out.println("     - Intermediate representation (IR) olusturuluyor");
        System.out.println("     - Register allocation yapiliyor");
        System.out.println("     - Assembly code uretiliyor");

        // Simulasyon
        simulateProcessing(1500);

        System.out.println("     [OK] 234 satir assembly code uretildi");
        System.out.println("     [OK] Code generation tamamlandi\n");
    }

    public void generateObjectFile() {
        System.out.println("  [CODE GENERATOR] Object file olusturuluyor...");
        simulateProcessing(600);
        System.out.println("     [OK] program.o dosyasi olusturuldu\n");
    }

    private void simulateProcessing(int ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

package structural.facade.compiler;

/**
 * Subsystem 1: Lexical Analyzer (Sozcuksel Analiz)
 * Kaynak kodu tokenlara ayirir
 */
public class LexicalAnalyzer {

    public void analyze(String sourceCode) {
        System.out.println("  [LEXICAL ANALYZER] Calisiyor...");
        System.out.println("     - Kaynak kod okunuyor: " + sourceCode.length() + " karakter");
        System.out.println("     - Bosluklar ve yorumlar temizleniyor");
        System.out.println("     - Tokenlar olusturuluyor");

        // Simulasyon
        simulateProcessing(800);

        System.out.println("     [OK] 47 token olusturuldu");
        System.out.println("     [OK] Lexical analysis tamamlandi\n");
    }

    public boolean checkSyntaxErrors() {
        System.out.println("  [LEXICAL ANALYZER] Sozdizimi hatalari kontrol ediliyor...");
        simulateProcessing(300);
        System.out.println("     [OK] Sozdizimi hatasi bulunamadi\n");
        return true;
    }

    private void simulateProcessing(int ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
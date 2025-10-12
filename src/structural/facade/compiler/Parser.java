package structural.facade.compiler;

/**
 * Subsystem 2: Parser (Sozdizimi Analizi)
 * Tokenlari alir ve Abstract Syntax Tree (AST) olusturur
 */
public class Parser {

    public void parse() {
        System.out.println("  [PARSER] Calisiyor...");
        System.out.println("     - Tokenlar okunuyor");
        System.out.println("     - Syntax tree olusturuluyor");
        System.out.println("     - Gramer kurallari kontrol ediliyor");

        // Simulasyon
        simulateProcessing(1000);

        System.out.println("     [OK] Abstract Syntax Tree (AST) olusturuldu");
        System.out.println("     [OK] Parsing tamamlandi\n");
    }

    public void validateSemantics() {
        System.out.println("  [PARSER] Semantik analiz yapiliyor...");
        System.out.println("     - Degisken tanimlari kontrol ediliyor");
        System.out.println("     - Tip uyumsuzluklari arastiriliyor");
        System.out.println("     - Kapsam kurallari dogrulaniyor");

        simulateProcessing(700);

        System.out.println("     [OK] Semantik analiz tamamlandi\n");
    }

    private void simulateProcessing(int ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

package structural.facade.compiler;

/**
 * FACADE CLASS - Compiler Facade
 *
 * FACADE PATTERN NEDİR?
 * =====================
 * Facade Pattern, karmasik bir alt sisteme basit bir arayuz saglar.
 * Bircok sinif ve metod yerine, tek bir sinif uzerinden islem yapilmasini saglar.
 *
 * BU ORNEKTE:
 * ===========
 * Bir compiler'in karmasik surecleri (lexical analysis, parsing, optimization,
 * code generation, linking) CompilerFacade sayesinde basit metod cagrilari ile yapilir.
 *
 * FACADE OLMADAN:
 * ===============
 * lexicalAnalyzer.analyze(code);
 * lexicalAnalyzer.checkSyntaxErrors();
 * parser.parse();
 * parser.validateSemantics();
 * optimizer.optimize();
 * optimizer.performInlining();
 * optimizer.removeUnusedCode();
 * codeGenerator.generateCode();
 * codeGenerator.generateObjectFile();
 * linker.link();
 * linker.createExecutable("program.exe");
 * errorHandler.generateReport();
 *
 * FACADE ILE:
 * ===========
 * compilerFacade.compile("mycode.java");
 */
public class CompilerFacade {

    // Karmasik alt sistemler (subsystems)
    private LexicalAnalyzer lexicalAnalyzer;
    private Parser parser;
    private Optimizer optimizer;
    private CodeGenerator codeGenerator;
    private Linker linker;
    private ErrorHandler errorHandler;

    /**
     * Constructor - Tum alt sistemleri baslatir
     */
    public CompilerFacade() {
        this.lexicalAnalyzer = new LexicalAnalyzer();
        this.parser = new Parser();
        this.optimizer = new Optimizer();
        this.codeGenerator = new CodeGenerator();
        this.linker = new Linker();
        this.errorHandler = new ErrorHandler();
    }

    /**
     * FACADE METOD 1: Basit Derleme
     * Tum karmasik sureci tek bir metod ile yapar
     */
    public void compile(String sourceFile) {
        System.out.println("╔" + "═".repeat(70) + "╗");
        System.out.println("║  DERLEME BASLIYOR: " + sourceFile + " ".repeat(70 - 21 - sourceFile.length()) + "║");
        System.out.println("╚" + "═".repeat(70) + "╝\n");

        long startTime = System.currentTimeMillis();

        // Hata yoneticisini baslat
        errorHandler.initialize();

        // 1. Lexical Analysis (Sozcuksel Analiz)
        System.out.println("┌─ PHASE 1: LEXICAL ANALYSIS ─────────────────────────────────┐");
        lexicalAnalyzer.analyze(readSourceCode(sourceFile));
        lexicalAnalyzer.checkSyntaxErrors();
        System.out.println("└──────────────────────────────────────────────────────────────┘\n");

        // 2. Parsing (Sozdizimi Analizi)
        System.out.println("┌─ PHASE 2: PARSING & SEMANTIC ANALYSIS ──────────────────────┐");
        parser.parse();
        parser.validateSemantics();
        System.out.println("└──────────────────────────────────────────────────────────────┘\n");

        // 3. Optimization (Optimizasyon)
        System.out.println("┌─ PHASE 3: OPTIMIZATION ──────────────────────────────────────┐");
        optimizer.optimize();
        optimizer.performInlining();
        optimizer.removeUnusedCode();
        System.out.println("└──────────────────────────────────────────────────────────────┘\n");

        // 4. Code Generation (Kod Uretimi)
        System.out.println("┌─ PHASE 4: CODE GENERATION ───────────────────────────────────┐");
        codeGenerator.generateCode();
        codeGenerator.generateObjectFile();
        System.out.println("└──────────────────────────────────────────────────────────────┘\n");

        // 5. Linking (Baglama)
        System.out.println("┌─ PHASE 5: LINKING ───────────────────────────────────────────┐");
        linker.link();
        String executableName = sourceFile.replace(".java", ".exe");
        linker.createExecutable(executableName);
        System.out.println("└──────────────────────────────────────────────────────────────┘\n");

        // 6. Final Report
        System.out.println("┌─ FINAL REPORT ───────────────────────────────────────────────┐");
        errorHandler.checkForErrors();
        errorHandler.generateReport();

        long endTime = System.currentTimeMillis();
        double duration = (endTime - startTime) / 1000.0;

        System.out.println("  [TIME] Toplam sure: " + duration + " saniye");
        System.out.println("  [OK] " + executableName + " basariyla olusturuldu!");
        System.out.println("└──────────────────────────────────────────────────────────────┘\n");
    }

    /**
     * FACADE METOD 2: Hizli Derleme (Optimizasyon olmadan)
     * Daha hizli derleme icin optimization atliyor
     */
    public void quickCompile(String sourceFile) {
        System.out.println("╔" + "═".repeat(70) + "╗");
        System.out.println("║  HIZLI DERLEME: " + sourceFile + " ".repeat(70 - 17 - sourceFile.length()) + "║");
        System.out.println("╚" + "═".repeat(70) + "╝\n");

        long startTime = System.currentTimeMillis();

        errorHandler.initialize();

        System.out.println("Lexical Analysis...");
        lexicalAnalyzer.analyze(readSourceCode(sourceFile));

        System.out.println("Parsing...");
        parser.parse();

        System.out.println("Code Generation...");
        codeGenerator.generateCode();
        codeGenerator.generateObjectFile();

        System.out.println("Linking...");
        linker.link();
        String executableName = sourceFile.replace(".java", ".exe");
        linker.createExecutable(executableName);

        long endTime = System.currentTimeMillis();
        double duration = (endTime - startTime) / 1000.0;

        System.out.println("\n[OK] Hizli derleme tamamlandi!");
        System.out.println("[TIME] Sure: " + duration + " saniye");
        System.out.println("[FILE] Output: " + executableName + "\n");
    }

    /**
     * FACADE METOD 3: Debug Derlemesi
     * Debug bilgileri ile derleme yapar
     */
    public void compileWithDebug(String sourceFile) {
        System.out.println("╔" + "═".repeat(70) + "╗");
        System.out.println("║  DEBUG DERLEME: " + sourceFile + " ".repeat(70 - 17 - sourceFile.length()) + "║");
        System.out.println("╚" + "═".repeat(70) + "╝\n");

        errorHandler.initialize();

        System.out.println("Debug modda lexical analysis yapiliyor...");
        lexicalAnalyzer.analyze(readSourceCode(sourceFile));
        lexicalAnalyzer.checkSyntaxErrors();

        System.out.println("Debug symbols ile parsing yapiliyor...");
        parser.parse();
        parser.validateSemantics();

        System.out.println("Debug bilgileri ile code generation...");
        codeGenerator.generateCode();
        codeGenerator.generateObjectFile();

        System.out.println("Debug info linking...");
        linker.link();
        String executableName = sourceFile.replace(".java", "_debug.exe");
        linker.createExecutable(executableName);

        System.out.println("\n[OK] Debug derlemesi tamamlandi!");
        System.out.println("[FILE] Output: " + executableName);
        System.out.println("[INFO] Debug symbols eklendi\n");
    }

    /**
     * FACADE METOD 4: Sadece Syntax Check
     * Kod derlemeden sadece syntax kontrolu yapar
     */
    public boolean checkSyntax(String sourceFile) {
        System.out.println("Syntax kontrolu yapiliyor: " + sourceFile);

        lexicalAnalyzer.analyze(readSourceCode(sourceFile));
        boolean isValid = lexicalAnalyzer.checkSyntaxErrors();

        if (isValid) {
            System.out.println("[OK] Syntax dogru!\n");
        } else {
            System.out.println("[ERROR] Syntax hatalari bulundu!\n");
        }

        return isValid;
    }

    /**
     * Kaynak kodu okur (simulasyon)
     */
    private String readSourceCode(String filename) {
        return "public class Main { public static void main(String[] args) { System.out.println(\"Hello World\"); } }";
    }
}

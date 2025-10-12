package structural.facade.compiler;

/**
 * FACADE PATTERN - COMPILER ORNEGI DEMO
 *
 * FACADE PATTERN NEDIR?
 * =====================
 * Facade (Cephe) Pattern, karmasik bir alt sistem kumesine basit ve tek bir arayuz saglar.
 * Karmasikligi gizleyerek, sistemi kullanmayi kolaylastirir.
 *
 * COMPILER ORNEGINDE:
 * ===================
 * Bir compiler'in icinde bircok karmasik islem vardir:
 * - Lexical Analysis (Sozcuksel Analiz)
 * - Parsing (Sozdizimi Analizi)
 * - Semantic Analysis (Anlamsal Analiz)
 * - Optimization (Optimizasyon)
 * - Code Generation (Kod Uretimi)
 * - Linking (Baglama)
 *
 * FACADE OLMADAN:
 * ===============
 * Kullanicinin tum bu adimlari manuel olarak cagirmasi gerekir:
 *
 * LexicalAnalyzer lexer = new LexicalAnalyzer();
 * Parser parser = new Parser();
 * Optimizer optimizer = new Optimizer();
 * CodeGenerator generator = new CodeGenerator();
 * Linker linker = new Linker();
 * ErrorHandler errorHandler = new ErrorHandler();
 *
 * errorHandler.initialize();
 * lexer.analyze(code);
 * lexer.checkSyntaxErrors();
 * parser.parse();
 * parser.validateSemantics();
 * optimizer.optimize();
 * optimizer.performInlining();
 * optimizer.removeUnusedCode();
 * generator.generateCode();
 * generator.generateObjectFile();
 * linker.link();
 * linker.createExecutable("output.exe");
 * errorHandler.generateReport();
 *
 * FACADE ILE:
 * ===========
 * Tek bir satirda tum islem yapilir:
 *
 * CompilerFacade compiler = new CompilerFacade();
 * compiler.compile("Main.java");
 *
 * AVANTAJLAR:
 * ===========
 * - Karmasikligi gizler
 * - Kullanimi kolaylastirir
 * - Alt sistemlerle gevsek baglilik (loose coupling)
 * - Daha okunabilir kod
 * - Tek sorumluluk prensibi
 */
public class CompilerFacadeDemo {

    public static void main(String[] args) {
        System.out.println("╔" + "═".repeat(78) + "╗");
        System.out.println("║" + " ".repeat(18) + "FACADE PATTERN - COMPILER ORNEGI" + " ".repeat(28) + "║");
        System.out.println("╚" + "═".repeat(78) + "╝\n");

        // Facade nesnesini olustur
        CompilerFacade compiler = new CompilerFacade();

        System.out.println("FACADE PATTERN AVANTAJLARI:\n");
        System.out.println("1. Karmasik alt sistemleri basit arayuz ile kullanabiliyoruz");
        System.out.println("2. Tum derleme sureci tek bir metod cagrisi ile yapiliyor");
        System.out.println("3. Alt sistemlerin detaylarini bilmeye gerek yok");
        System.out.println("4. Kod daha okunabilir ve bakimi kolay\n");

        waitForUser();

        // Demo 1: Standart Derleme
        demonstrateStandardCompilation(compiler);

        waitForUser();

        // Demo 2: Hizli Derleme
        demonstrateQuickCompilation(compiler);

        waitForUser();

        // Demo 3: Debug Derlemesi
        demonstrateDebugCompilation(compiler);

        waitForUser();

        // Demo 4: Sadece Syntax Kontrolu
        demonstrateSyntaxCheck(compiler);

        waitForUser();

        // Demo 5: Facade vs Manuel Karsilastirma
        demonstrateComparison();

        System.out.println("\n" + "╔" + "═".repeat(78) + "╗");
        System.out.println("║" + " ".repeat(22) + "DEMO TAMAMLANDI!" + " ".repeat(41) + "║");
        System.out.println("╚" + "═".repeat(78) + "╝\n");
    }

    /**
     * DEMO 1: Standart Tam Derleme
     * Tum optimizasyonlar ve kontroller ile tam derleme
     */
    private static void demonstrateStandardCompilation(CompilerFacade compiler) {
        System.out.println("\n" + "▶".repeat(40));
        System.out.println("1. STANDART TAM DERLEME");
        System.out.println("▶".repeat(40));

        System.out.println("\nAciklama:");
        System.out.println("Facade sayesinde karmasik derleme sureci tek satirda yapiliyor!");
        System.out.println("Arkada 6 farkli subsystem calisiyor ama biz sadece 1 metod cagiriyoruz.\n");

        // TEK SATIRDA TUM ISLEM!
        compiler.compile("HelloWorld.java");

        System.out.println("Sonuc: Karmasik derleme sureci basit bir arayuz ile yapildi!");
    }

    /**
     * DEMO 2: Hizli Derleme
     * Optimizasyon olmadan hizli derleme
     */
    private static void demonstrateQuickCompilation(CompilerFacade compiler) {
        System.out.println("\n" + "▶".repeat(40));
        System.out.println("2. HIZLI DERLEME (Optimizasyon Yok)");
        System.out.println("▶".repeat(40));

        System.out.println("\nAciklama:");
        System.out.println("Facade farkli derleme modlari da sunabilir.");
        System.out.println("Hizli test icin optimization adimini atliyoruz.\n");

        compiler.quickCompile("TestProgram.java");

        System.out.println("Sonuc: Farkli senaryolar icin ozellesmis metodlar!");
    }

    /**
     * DEMO 3: Debug Derlemesi
     * Debug bilgileri ile derleme
     */
    private static void demonstrateDebugCompilation(CompilerFacade compiler) {
        System.out.println("\n" + "▶".repeat(40));
        System.out.println("3. DEBUG DERLEMESI");
        System.out.println("▶".repeat(40));

        System.out.println("\nAciklama:");
        System.out.println("Gelistirme sirasinda debug bilgileri gerekebilir.");
        System.out.println("Facade bu senaryoyu da basit bir arayuz ile sagliyor.\n");

        compiler.compileWithDebug("Calculator.java");

        System.out.println("Sonuc: Ozellesmis derleme senaryolari kolay!");
    }

    /**
     * DEMO 4: Sadece Syntax Kontrolu
     * Derleme yapmadan sadece syntax kontrolu
     */
    private static void demonstrateSyntaxCheck(CompilerFacade compiler) {
        System.out.println("\n" + "▶".repeat(40));
        System.out.println("4. SYNTAX KONTROLU");
        System.out.println("▶".repeat(40));

        System.out.println("\nAciklama:");
        System.out.println("Bazen sadece syntax'in dogru olup olmadigini kontrol etmek isteriz.");
        System.out.println("Facade bunu da basit bir metod ile sagliyor.\n");

        boolean isValid1 = compiler.checkSyntax("ValidCode.java");
        System.out.println("ValidCode.java -> " + (isValid1 ? "Gecerli" : "Hatali"));

        System.out.println("\nSonuc: Kismi islemler de yapilabiliyor!");
    }

    /**
     * DEMO 5: Facade vs Manuel Kullanim Karsilastirmasi
     * Facade pattern'in avantajlarini gosterir
     */
    private static void demonstrateComparison() {
        System.out.println("\n" + "▶".repeat(40));
        System.out.println("5. FACADE vs MANUEL KULLANIM");
        System.out.println("▶".repeat(40));

        System.out.println("\n" + "═".repeat(78));
        System.out.println("FACADE OLMADAN (Manuel Kullanim)");
        System.out.println("═".repeat(78));

        System.out.println("\nKarmasik ve hata yapilmasi kolay:\n");
        System.out.println("  LexicalAnalyzer lexer = new LexicalAnalyzer();");
        System.out.println("  Parser parser = new Parser();");
        System.out.println("  Optimizer optimizer = new Optimizer();");
        System.out.println("  CodeGenerator generator = new CodeGenerator();");
        System.out.println("  Linker linker = new Linker();");
        System.out.println("  ErrorHandler errorHandler = new ErrorHandler();");
        System.out.println("  ");
        System.out.println("  errorHandler.initialize();");
        System.out.println("  lexer.analyze(sourceCode);");
        System.out.println("  lexer.checkSyntaxErrors();");
        System.out.println("  parser.parse();");
        System.out.println("  parser.validateSemantics();");
        System.out.println("  optimizer.optimize();");
        System.out.println("  optimizer.performInlining();");
        System.out.println("  optimizer.removeUnusedCode();");
        System.out.println("  generator.generateCode();");
        System.out.println("  generator.generateObjectFile();");
        System.out.println("  linker.link();");
        System.out.println("  linker.createExecutable(\"output.exe\");");
        System.out.println("  errorHandler.generateReport();");

        System.out.println("\n  - 13 satir kod");
        System.out.println("  - 6 farkli sinif olusturuldu");
        System.out.println("  - Adimlari bilmek zorundasiniz");
        System.out.println("  - Sirayi yanlis yaparsaniz hata alirsiniz");
        System.out.println("  - Her yerde tekrar yazmak gerekir");

        System.out.println("\n" + "═".repeat(78));
        System.out.println("FACADE ILE (Basit Kullanim)");
        System.out.println("═".repeat(78));

        System.out.println("\nBasit ve anlasilir:\n");
        System.out.println("  CompilerFacade compiler = new CompilerFacade();");
        System.out.println("  compiler.compile(\"HelloWorld.java\");");

        System.out.println("\n  + Sadece 2 satir kod");
        System.out.println("  + 1 sinif yeterli");
        System.out.println("  + Ic detaylari bilmeye gerek yok");
        System.out.println("  + Hata yapma riski cok dusuk");
        System.out.println("  + Kod tekrari yok");

        System.out.println("\n" + "═".repeat(78));
        System.out.println("FACADE PATTERN AVANTAJLARI");
        System.out.println("═".repeat(78));

        System.out.println("\n1. BASITLIK");
        System.out.println("   Karmasik islemler basit metod cagrilari ile yapilir");

        System.out.println("\n2. GEVSEK BAGLILIK (Loose Coupling)");
        System.out.println("   Istemci kod, alt sistemlerden bagimsizdir");

        System.out.println("\n3. KOD TEKRARI YOK");
        System.out.println("   Ortak islemler tek yerde toplanir");

        System.out.println("\n4. DAHA OKUNABILIR KOD");
        System.out.println("   Kodun amaci acikca gorulur");

        System.out.println("\n5. KOLAY BAKIM");
        System.out.println("   Alt sistemler degisse bile Facade arayuzu sabit kalabilir");

        System.out.println("\n6. ESNEKLIK");
        System.out.println("   Farkli kullanim senaryolari icin ozellesmis metodlar");

        System.out.println("\n" + "═".repeat(78));
        System.out.println("FACADE PATTERN NE ZAMAN KULLANILIR?");
        System.out.println("═".repeat(78));

        System.out.println("\n1. Karmasik sistemleri basitlestirmek icin");
        System.out.println("   Ornek: Compiler, Database connections, Web services");

        System.out.println("\n2. Alt sistemlere bagimliligi azaltmak icin");
        System.out.println("   Ornek: 3rd party library'leri sarmalamak");

        System.out.println("\n3. Katmanlar arasi arayuz olusturmak icin");
        System.out.println("   Ornek: Business layer -> Data layer");

        System.out.println("\n4. Legacy kod ile calisirken");
        System.out.println("   Ornek: Eski sistemleri modern arayuz ile kullanma");

        System.out.println("\n" + "═".repeat(78));
        System.out.println("GERCEK DUNYA ORNEKLERI");
        System.out.println("═".repeat(78));

        System.out.println("\n1. COMPILER'LAR");
        System.out.println("   javac, gcc, clang - Karmasik derleme surecini basit komutlar ile yapar");

        System.out.println("\n2. BANKA SISTEMLERI");
        System.out.println("   Para transferi: Bircok alt sistem kontrolu tek islemde");

        System.out.println("\n3. HASTANE YONETIM SISTEMLERI");
        System.out.println("   Randevu alma: Doktor, servis, odeme sistemleri koordinasyonu");

        System.out.println("\n4. E-TICARET");
        System.out.println("   Siparis verme: Stok, odeme, kargo sistemleri tek arayuz ile");

        System.out.println("\n5. UYGULAMA FRAMEWORK'LERI");
        System.out.println("   Spring Boot, Django - Karmasik yapilandirmalari basitlestirir");

        System.out.println("\n6. OYUN MOTORLARI");
        System.out.println("   Unity, Unreal - Grafik, fizik, ses sistemlerini basit API ile sunar");
    }

    /**
     * Kullanicinin Enter tusuna basmasini bekler
     */
    private static void waitForUser() {
        System.out.println("\n" + "─".repeat(78));
        System.out.println("Devam etmek icin Enter'a basin...");
        System.out.println("─".repeat(78));
        try {
            System.in.read();
            // Ekstra karakterleri temizle
            while (System.in.available() > 0) {
                System.in.read();
            }
        } catch (Exception e) {
            // Hata durumunda devam et
        }
    }
}

package structural.composite;

import java.util.List;

/**
 * COMPOSITE PATTERN DETAYLI DEMO
 *
 * COMPOSITE PATTERN NEDİR?
 * ========================
 * Composite Pattern, nesneleri ağaç yapısında (tree structure) organize etmek için kullanılır.
 * Tek bir nesne ile bir grup nesneyi aynı şekilde ele almamızı sağlar.
 *
 * NE ZAMAN KULLANILIR?
 * ====================
 * - Parça-bütün hiyerarşileri oluşturmak istediğinizde
 * - Tek nesneler ve kompozit nesneler arasında fark gözetmeden işlem yapmak istediğinizde
 * - Ağaç yapıları modellemek istediğinizde
 *
 * ÖRNEKLER:
 * =========
 * - Dosya sistemi (Dosya/Klasör)
 * - Organizasyon şeması (Çalışan/Departman)
 * - Grafik şekiller (Şekil/Grup)
 * - Menü sistemleri (MenuItem/Menu)
 *
 * BİLEŞENLER:
 * ===========
 * 1. Component (FileComponent): Ortak arayüz
 * 2. Leaf (File): Çocuğu olmayan yaprak nesneler
 * 3. Composite (Folder): Çocukları olan kompozit nesneler
 */
public class CompositePatternDemo {

    public static void main(String[] args) {
        System.out.println("╔" + "═".repeat(80) + "╗");
        System.out.println("║" + " ".repeat(20) + "COMPOSITE PATTERN - DETAYLI ÖRNEK" + " ".repeat(27) + "║");
        System.out.println("╚" + "═".repeat(80) + "╝");

        // Temel Örnek
        demonstrateBasicComposite();

        // Karmaşık Ağaç Yapısı
        demonstrateComplexTree();

        // Dosya Arama
        demonstrateSearch();

        // Yetki Yönetimi
        demonstratePermissions();

        // İstatistikler
        demonstrateStatistics();

        // Pratik Kullanım Senaryoları
        demonstrateRealWorldScenarios();
    }

    /**
     * 1. TEMEL COMPOSITE KULLANIMI
     * =============================
     * Basit bir dosya sistemi yapısı oluşturma
     */
    private static void demonstrateBasicComposite() {
        System.out.println("\n" + "▶".repeat(40));
        System.out.println("1️⃣  TEMEL COMPOSITE KULLANIMI");
        System.out.println("▶".repeat(40));

        System.out.println("\n💡 Açıklama:");
        System.out.println("Composite Pattern sayesinde dosya ve klasörleri aynı interface ile");
        System.out.println("yönetebiliriz. Klasör içinde dosya veya başka klasörler olabilir.\n");

        // Dosyalar oluştur (Leaf nesneler)
        FileComponent file1 = new File("README.txt", 50);
        FileComponent file2 = new File("config.json", 30);

        // Klasör oluştur (Composite nesne)
        Folder projectFolder = new Folder("MyProject");

        // Klasöre dosyaları ekle
        projectFolder.add(file1);
        projectFolder.add(file2);

        // Yapıyı göster - Tüm elemanlar aynı interface'i kullanır
        System.out.println("\n📂 Proje Yapısı:");
        projectFolder.showDetailsWithIndent("");

        // Toplam boyut hesaplama - Recursive olarak tüm dosyaların boyutu toplanır
        System.out.println("\n💾 Toplam Boyut: " + projectFolder.getSize() + " KB");

        System.out.println("\n✅ Sonuç: Dosya ve klasörü aynı şekilde kullanabiliyoruz!");
    }

    /**
     * 2. KARMAŞIK AĞAÇ YAPISI
     * ========================
     * Gerçekçi bir proje yapısı oluşturma
     */
    private static void demonstrateComplexTree() {
        System.out.println("\n\n" + "▶".repeat(40));
        System.out.println("2️⃣  KARMAŞIK AĞAÇ YAPISI");
        System.out.println("▶".repeat(40));

        System.out.println("\n💡 Açıklama:");
        System.out.println("Composite Pattern'ın en güçlü özelliği: İç içe (nested) yapılar");
        System.out.println("oluşturabilmemiz. Bir klasör içinde başka klasörler olabilir.\n");

        // Root klasör oluştur
        Folder root = new Folder("WebProject");

        // Src klasörü ve içeriği
        Folder src = new Folder("src");
        src.add(new File("App.java", 150));
        src.add(new File("Main.java", 80));

        // Controllers klasörü
        Folder controllers = new Folder("controllers");
        controllers.add(new File("UserController.java", 200));
        controllers.add(new File("ProductController.java", 180));
        src.add(controllers);

        // Models klasörü
        Folder models = new Folder("models");
        models.add(new File("User.java", 120));
        models.add(new File("Product.java", 100));
        src.add(models);

        // Resources klasörü ve içeriği
        Folder resources = new Folder("resources");

        Folder images = new Folder("images");
        images.add(new File("logo.png", 500));
        images.add(new File("banner.jpg", 800));
        resources.add(images);

        Folder css = new Folder("css");
        css.add(new File("style.css", 60));
        css.add(new File("responsive.css", 45));
        resources.add(css);

        // Test klasörü
        Folder test = new Folder("test");
        test.add(new File("UserTest.java", 90));
        test.add(new File("ProductTest.java", 85));

        // Docs klasörü
        Folder docs = new Folder("docs");
        docs.add(new File("README.md", 40));
        docs.add(new File("API.pdf", 300));

        // Root'a ekle
        root.add(src);
        root.add(resources);
        root.add(test);
        root.add(docs);
        root.add(new File("pom.xml", 25));
        root.add(new File(".gitignore", 5));

        // Ağaç yapısını göster
        System.out.println("🌳 Proje Ağacı:");
        root.showDetailsWithIndent("");

        System.out.println("\n📊 Toplam Proje Boyutu: " + root.getSize() + " KB");

        System.out.println("\n✅ Sonuç: Karmaşık iç içe yapılar kolayca yönetilebiliyor!");
    }

    /**
     * 3. DOSYA ARAMA
     * ==============
     * Ağaç yapısında arama yapma
     */
    private static void demonstrateSearch() {
        System.out.println("\n\n" + "▶".repeat(40));
        System.out.println("3️⃣  DOSYA ARAMA İŞLEMLERİ");
        System.out.println("▶".repeat(40));

        System.out.println("\n💡 Açıklama:");
        System.out.println("Composite Pattern ile recursive arama yapabiliriz.");
        System.out.println("Hem dosya hem de klasör isimlerine göre arama yapılabilir.\n");

        // Basit bir yapı oluştur
        Folder root = new Folder("Documents");

        Folder work = new Folder("Work");
        work.add(new File("report.pdf", 250));
        work.add(new File("presentation.pptx", 400));

        Folder personal = new Folder("Personal");
        personal.add(new File("photo.jpg", 600));
        personal.add(new File("notes.txt", 20));

        root.add(work);
        root.add(personal);
        root.add(new File("todo.txt", 15));

        System.out.println("🔍 Arama İşlemleri:\n");

        // İsme göre arama
        System.out.println("1. 'report.pdf' dosyasını ara:");
        FileComponent found1 = root.find("report.pdf");
        if (found1 != null) {
            System.out.println("   ✅ Bulundu: " + found1.getName() + " (" + found1.getType() + ")");
        }

        System.out.println("\n2. 'Personal' klasörünü ara:");
        FileComponent found2 = root.find("Personal");
        if (found2 != null) {
            System.out.println("   ✅ Bulundu: " + found2.getName() + " (" + found2.getType() + ")");
        }

        System.out.println("\n3. Olmayan bir dosyayı ara:");
        FileComponent found3 = root.find("notexist.txt");
        if (found3 == null) {
            System.out.println("   ❌ Bulunamadı!");
        }

        // Uzantıya göre arama
        System.out.println("\n4. Tüm '.txt' dosyalarını bul:");
        List<FileComponent> txtFiles = root.findByExtension("txt");
        System.out.println("   📄 Bulunan " + txtFiles.size() + " adet .txt dosyası:");
        for (FileComponent file : txtFiles) {
            System.out.println("      - " + file.getName());
        }

        System.out.println("\n✅ Sonuç: Recursive arama kolayca yapılabiliyor!");
    }

    /**
     * 4. YETKİ YÖNETİMİ
     * =================
     * Dosya ve klasör yetkileri
     */
    private static void demonstratePermissions() {
        System.out.println("\n\n" + "▶".repeat(40));
        System.out.println("4️⃣  YETKİ YÖNETİMİ");
        System.out.println("▶".repeat(40));

        System.out.println("\n💡 Açıklama:");
        System.out.println("Dosya ve klasörlere yetki atayabiliriz.");
        System.out.println("Composite Pattern bu özellikleri de yönetebilir.\n");

        // Farklı yetkilerle dosyalar oluştur
        File readOnlyFile = new File("readonly.txt", 30, "Admin", true, false);
        File normalFile = new File("normal.txt", 20);
        File noAccessFile = new File("noaccess.txt", 50, "System", false, false);

        // Yetkili ve yetkisiz klasörler
        Folder publicFolder = new Folder("Public");
        Folder privateFolder = new Folder("Private", "Admin", false, false);

        publicFolder.add(normalFile);
        publicFolder.add(readOnlyFile);

        System.out.println("🔒 Yetki Kontrolleri:\n");

        System.out.println("1. Normal dosyaya yazma:");
        normalFile.writeContent("Merhaba Dünya");

        System.out.println("\n2. Salt-okunur dosyaya yazma:");
        readOnlyFile.writeContent("Bu yazılmaz");

        System.out.println("\n3. Erişim yok dosyasını okuma:");
        noAccessFile.readContent();

        System.out.println("\n4. Public klasöre dosya ekleme:");
        publicFolder.add(new File("new.txt", 10));

        System.out.println("\n5. Private klasöre dosya ekleme:");
        privateFolder.add(new File("secret.txt", 10));

        System.out.println("\n✅ Sonuç: Yetki yönetimi başarıyla uygulanıyor!");
    }

    /**
     * 5. İSTATİSTİKLER
     * ================
     * Klasör istatistikleri ve analizleri
     */
    private static void demonstrateStatistics() {
        System.out.println("\n\n" + "▶".repeat(40));
        System.out.println("5️⃣  İSTATİSTİK VE ANALİZ");
        System.out.println("▶".repeat(40));

        System.out.println("\n💡 Açıklama:");
        System.out.println("Composite Pattern ile ağaç yapısı üzerinde analizler yapabiliriz.\n");

        // Medya klasörü oluştur
        Folder media = new Folder("MediaLibrary");

        Folder videos = new Folder("Videos");
        videos.add(new File("movie1.mp4", 1500));
        videos.add(new File("movie2.mp4", 1800));
        videos.add(new File("tutorial.mp4", 500));

        Folder music = new Folder("Music");
        music.add(new File("song1.mp3", 4000));
        music.add(new File("song2.mp3", 3500));
        music.add(new File("song3.mp3", 4200));

        Folder photos = new Folder("Photos");
        photos.add(new File("vacation1.jpg", 800));
        photos.add(new File("vacation2.jpg", 750));
        photos.add(new File("family.png", 600));

        media.add(videos);
        media.add(music);
        media.add(photos);

        System.out.println("📊 Medya Kütüphanesi Analizi:\n");

        // Genel istatistikler
        media.showStatistics();

        // Alt klasör istatistikleri
        System.out.println();
        videos.showStatistics();

        System.out.println();
        music.showStatistics();

        System.out.println();
        photos.showStatistics();

        // Uzantı bazlı analiz
        System.out.println("\n📹 Video dosyaları:");
        List<FileComponent> mp4Files = media.findByExtension("mp4");
        int totalVideoSize = 0;
        for (FileComponent file : mp4Files) {
            System.out.println("   - " + file.getName() + " (" + file.getSize() + " KB)");
            totalVideoSize += file.getSize();
        }
        System.out.println("   Toplam video boyutu: " + totalVideoSize + " KB");

        System.out.println("\n✅ Sonuç: Detaylı analizler kolayca yapılabiliyor!");
    }

    /**
     * 6. GERÇEK DÜNYA SENARYOLARI
     * ============================
     * Pratik kullanım örnekleri
     */
    private static void demonstrateRealWorldScenarios() {
        System.out.println("\n\n" + "▶".repeat(40));
        System.out.println("6️⃣  GERÇEK DÜNYA SENARYOLARI");
        System.out.println("▶".repeat(40));

        System.out.println("\n💡 Composite Pattern Kullanım Alanları:\n");

        System.out.println("📁 1. DOSYA SİSTEMLERİ");
        System.out.println("   - Windows Explorer");
        System.out.println("   - macOS Finder");
        System.out.println("   - Linux dosya yöneticileri");

        System.out.println("\n🏢 2. ORGANİZASYON ŞEMALARI");
        System.out.println("   - Şirket departmanları");
        System.out.println("   - Çalışan hiyerarşileri");
        System.out.println("   - Yönetim yapıları");

        System.out.println("\n🎨 3. GRAFİK UYGULAMALARI");
        System.out.println("   - Photoshop layer grupları");
        System.out.println("   - Figma komponentleri");
        System.out.println("   - CAD yazılımları");

        System.out.println("\n🍔 4. MENÜ SİSTEMLERİ");
        System.out.println("   - Uygulama menüleri");
        System.out.println("   - Web sitesi navigasyonları");
        System.out.println("   - Dropdown menüler");

        System.out.println("\n📦 5. ÜRÜN KATEGORİLERİ");
        System.out.println("   - E-ticaret kategorileri");
        System.out.println("   - Ürün ağaçları");
        System.out.println("   - Envanter yönetimi");

        System.out.println("\n🌲 6. XML/HTML DOM");
        System.out.println("   - HTML element ağacı");
        System.out.println("   - XML dokümanları");
        System.out.println("   - JSON yapıları");

        System.out.println("\n\n" + "═".repeat(80));
        System.out.println("💡 COMPOSITE PATTERN'IN AVANTAJLARI");
        System.out.println("═".repeat(80));

        System.out.println("\n✅ 1. UNIFORM INTERFACE");
        System.out.println("   Tek nesneler ve kompozit nesneler aynı şekilde kullanılır");

        System.out.println("\n✅ 2. RECURSIVE İŞLEMLER");
        System.out.println("   Ağaç yapısı otomatik olarak traverse edilir");

        System.out.println("\n✅ 3. KOLAY GENİŞLETME");
        System.out.println("   Yeni bileşen türleri kolayca eklenebilir");

        System.out.println("\n✅ 4. POLYMORPHISM");
        System.out.println("   Farklı nesneler aynı arayüz üzerinden yönetilir");

        System.out.println("\n✅ 5. OPEN/CLOSED PRENSİBİ");
        System.out.println("   Mevcut kodu değiştirmeden yeni özellikler eklenebilir");

        System.out.println("\n\n" + "═".repeat(80));
        System.out.println("⚠️  DİKKAT EDİLMESİ GEREKENLER");
        System.out.println("═".repeat(80));

        System.out.println("\n❗ 1. PERFORMANS");
        System.out.println("   Çok derin ağaçlarda recursive işlemler yavaş olabilir");

        System.out.println("\n❗ 2. BELLEK KULLANIMI");
        System.out.println("   Büyük ağaç yapıları çok bellek tüketebilir");

        System.out.println("\n❗ 3. TÜR GÜVENLİĞİ");
        System.out.println("   Interface kullandığımız için bazı özgün metodlara erişim zor olabilir");

        System.out.println("\n❗ 4. KARMAŞIKLIK");
        System.out.println("   Basit durumlarda gereksiz karmaşıklık yaratabilir");

        System.out.println("\n\n" + "╔" + "═".repeat(80) + "╗");
        System.out.println("║" + " ".repeat(15) + "COMPOSITE PATTERN DEMO TAMAMLANDI! 🎉" + " ".repeat(26) + "║");
        System.out.println("╚" + "═".repeat(80) + "╝\n");
    }
}


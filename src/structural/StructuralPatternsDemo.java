package structural;

import structural.adapter.*;
import structural.bridge.*;
import structural.bridge.Circle;
import structural.bridge.Shape;
import structural.composite.*;
import structural.decorator.*;
import structural.facade.*;
import structural.flyweight.*;
import structural.proxy.*;

/**
 * Structural Design Patterns Demo
 * Bu sınıf tüm Structural Pattern örneklerini gösterir
 */
public class StructuralPatternsDemo {

    public static void main(String[] args) {
        System.out.println("=".repeat(60));
        System.out.println("STRUCTURAL DESIGN PATTERNS ÖRNEKLERI");
        System.out.println("=".repeat(60));

        demonstrateAdapter();
        demonstrateBridge();
        demonstrateComposite();
        demonstrateDecorator();
        demonstrateFacade();
        demonstrateFlyweight();
        demonstrateProxy();

        System.out.println("\n" + "=".repeat(60));
        System.out.println("TÜM STRUCTURAL PATTERN ÖRNEKLERİ TAMAMLANDI!");
        System.out.println("=".repeat(60));
    }

    private static void demonstrateAdapter() {
        System.out.println("\n1️⃣  ADAPTER PATTERN");
        System.out.println("-".repeat(60));

        // Eski MP3 çalar
        MediaPlayer mp3Player = new MP3Player();
        mp3Player.play("mp3", "song.mp3");

        // Adapter ile MP4 ve VLC desteği
        MediaPlayer mp4Player = new MediaAdapter("mp4");
        mp4Player.play("mp4", "video.mp4");

        MediaPlayer vlcPlayer = new MediaAdapter("vlc");
        vlcPlayer.play("vlc", "movie.vlc");
    }

    private static void demonstrateBridge() {
        System.out.println("\n2️⃣  BRIDGE PATTERN");
        System.out.println("-".repeat(60));

        Shape redCircle = new Circle(new RedColor(), 10);
        Shape blueSquare = new Square(new BlueColor(), 20);

        redCircle.draw();
        blueSquare.draw();
    }

    private static void demonstrateComposite() {
        System.out.println("\n3️⃣  COMPOSITE PATTERN");
        System.out.println("-".repeat(60));

        // Dosyalar oluştur
        FileComponent file1 = new File("Document.txt", 100);
        FileComponent file2 = new File("Image.jpg", 500);
        FileComponent file3 = new File("Video.mp4", 2000);

        // Klasörler oluştur
        Folder root = new Folder("Root");
        Folder documents = new Folder("Documents");
        Folder media = new Folder("Media");

        // Yapıyı oluştur
        documents.add(file1);
        media.add(file2);
        media.add(file3);
        root.add(documents);
        root.add(media);

        // Tüm yapıyı göster
        root.showDetails();
        System.out.println("Toplam boyut: " + root.getSize() + " KB");
    }

    private static void demonstrateDecorator() {
        System.out.println("\n4️⃣  DECORATOR PATTERN");
        System.out.println("-".repeat(60));

        // Basit kahve
        Coffee coffee = new SimpleCoffee();
        System.out.println(coffee.getDescription() + " - " + coffee.getCost() + " TL");

        // Süt ekle
        coffee = new MilkDecorator(coffee);
        System.out.println(coffee.getDescription() + " - " + coffee.getCost() + " TL");

        // Çikolata ekle
        coffee = new ChocolateDecorator(coffee);
        System.out.println(coffee.getDescription() + " - " + coffee.getCost() + " TL");

        // Karamel ekle
        coffee = new CaramelDecorator(coffee);
        System.out.println(coffee.getDescription() + " - " + coffee.getCost() + " TL");
    }

    private static void demonstrateFacade() {
        System.out.println("\n5️⃣  FACADE PATTERN");
        System.out.println("-".repeat(60));

        HomeTheaterFacade homeTheater = new HomeTheaterFacade();

        System.out.println("Film izlemeye başla:");
        homeTheater.watchMovie("Inception");

        System.out.println("\nFilm bitir:");
        homeTheater.endMovie();
    }

    private static void demonstrateFlyweight() {
        System.out.println("\n6️⃣  FLYWEIGHT PATTERN");
        System.out.println("-".repeat(60));

        ShapeFactory factory = new ShapeFactory();

        // Aynı renkteki şekiller paylaşılır
        for (int i = 0; i < 5; i++) {
            structural.flyweight.Shape circle = factory.getCircle("Red");
            circle.draw(i * 10, i * 10, 5);
        }

        for (int i = 0; i < 5; i++) {
            structural.flyweight.Shape circle = factory.getCircle("Blue");
            circle.draw(i * 20, i * 20, 10);
        }

        System.out.println("Toplam oluşturulan benzersiz renk: " + factory.getTotalShapes());
    }

    private static void demonstrateProxy() {
        System.out.println("\n7️⃣  PROXY PATTERN");
        System.out.println("-".repeat(60));

        Image image1 = new ProxyImage("photo1.jpg");
        Image image2 = new ProxyImage("photo2.jpg");

        // İlk çağrı - disk'ten yüklenecek
        System.out.println("İlk görüntüleme:");
        image1.display();

        // İkinci çağrı - cache'ten gelecek
        System.out.println("\nİkinci görüntüleme:");
        image1.display();

        // Yeni resim - disk'ten yüklenecek
        System.out.println("\nYeni resim:");
        image2.display();
    }
}


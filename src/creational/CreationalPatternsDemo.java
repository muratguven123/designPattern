package creational;

import creational.singleton.DatabaseConnection;
import creational.singleton.Logger;
import creational.factory.Vehicle;
import creational.factory.VehicleFactory;
import creational.abstractfactory.*;
import creational.builder.Computer;
import creational.prototype.Circle;
import creational.prototype.Rectangle;
import creational.prototype.Shape;

/**
 * Creational Design Patterns Demo
 * Bu sınıf tüm Creational Pattern örneklerini gösterir
 */
public class CreationalPatternsDemo {

    public static void main(String[] args) {
        System.out.println("=".repeat(60));
        System.out.println("CREATIONAL DESIGN PATTERNS ÖRNEKLERI");
        System.out.println("=".repeat(60));

        demonstrateSingleton();
        demonstrateFactory();
        demonstrateAbstractFactory();
        demonstrateBuilder();
        demonstratePrototype();

        System.out.println("\n" + "=".repeat(60));
        System.out.println("TÜM PATTERN ÖRNEKLERİ TAMAMLANDI!");
        System.out.println("=".repeat(60));
    }

    private static void demonstrateSingleton() {
        System.out.println("\n1️⃣  SINGLETON PATTERN");
        System.out.println("-".repeat(60));

        // DatabaseConnection - Eager Initialization
        DatabaseConnection db1 = DatabaseConnection.getInstance();
        DatabaseConnection db2 = DatabaseConnection.getInstance();

        System.out.println("db1 ve db2 aynı instance mı? " + (db1 == db2));
        db1.connect();

        // Logger - Lazy Initialization
        Logger logger1 = Logger.getInstance();
        Logger logger2 = Logger.getInstance();

        System.out.println("logger1 ve logger2 aynı instance mı? " + (logger1 == logger2));
        logger1.log("Uygulama başlatıldı");
        logger2.log("Singleton pattern çalışıyor");
    }

    private static void demonstrateFactory() {
        System.out.println("\n2️⃣  FACTORY METHOD PATTERN");
        System.out.println("-".repeat(60));

        Vehicle car = VehicleFactory.createVehicle("car");
        car.drive();

        Vehicle motorcycle = VehicleFactory.createVehicle("motorcycle");
        motorcycle.drive();

        Vehicle truck = VehicleFactory.createVehicle("truck");
        truck.drive();
    }

    private static void demonstrateAbstractFactory() {
        System.out.println("\n3️⃣  ABSTRACT FACTORY PATTERN");
        System.out.println("-".repeat(60));

        // Windows GUI
        GUIFactory windowsFactory = new WindowsFactory();
        Button windowsButton = windowsFactory.createButton();
        Checkbox windowsCheckbox = windowsFactory.createCheckbox();

        windowsButton.render();
        windowsButton.onClick();
        windowsCheckbox.render();
        windowsCheckbox.toggle();

        System.out.println();

        // Mac GUI
        GUIFactory macFactory = new MacFactory();
        Button macButton = macFactory.createButton();
        Checkbox macCheckbox = macFactory.createCheckbox();

        macButton.render();
        macButton.onClick();
        macCheckbox.render();
        macCheckbox.toggle();
    }

    private static void demonstrateBuilder() {
        System.out.println("\n4️⃣  BUILDER PATTERN");
        System.out.println("-".repeat(60));

        // Basit bilgisayar
        Computer basicComputer = new Computer.ComputerBuilder("Intel i5", "8GB")
                .setStorage("256GB SSD")
                .build();

        System.out.println(basicComputer);
        System.out.println();

        // Oyuncu bilgisayarı
        Computer gamingComputer = new Computer.ComputerBuilder("AMD Ryzen 9", "32GB")
                .setStorage("1TB NVMe SSD")
                .setGpu("NVIDIA RTX 4090")
                .setWifi(true)
                .setBluetooth(true)
                .build();

        System.out.println(gamingComputer);
    }

    private static void demonstratePrototype() {
        System.out.println("\n5️⃣  PROTOTYPE PATTERN");
        System.out.println("-".repeat(60));

        // Orijinal şekiller oluştur
        Circle originalCircle = new Circle(10, "Kırmızı");
        Rectangle originalRectangle = new Rectangle(20, 30, "Mavi");

        System.out.println("\nOrijinal şekiller:");
        originalCircle.draw();
        originalRectangle.draw();

        // Şekilleri klonla
        System.out.println("\nŞekiller kopyalanıyor...");
        Shape clonedCircle = originalCircle.clone();
        Shape clonedRectangle = originalRectangle.clone();

        System.out.println("\nKlonlanmış şekiller:");
        clonedCircle.draw();
        clonedRectangle.draw();

        // Orijinal referansla aynı mı kontrol et
        System.out.println("\noriginalCircle ve clonedCircle aynı nesne mi? "
                + (originalCircle == clonedCircle));
        System.out.println("originalRectangle ve clonedRectangle aynı nesne mi? "
                + (originalRectangle == clonedRectangle));
    }
}



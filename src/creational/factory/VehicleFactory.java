package creational.factory;

/**
 * Factory Method Pattern
 * Nesne oluşturma mantığını gizler ve interface üzerinden nesneleri döner
 */
public class VehicleFactory {

    public static Vehicle createVehicle(String type) {
        if (type == null || type.isEmpty()) {
            return null;
        }

        switch (type.toLowerCase()) {
            case "car":
                return new Car();
            case "motorcycle":
                return new Motorcycle();
            case "truck":
                return new Truck();
            default:
                throw new IllegalArgumentException("Bilinmeyen araç tipi: " + type);
        }
    }
}


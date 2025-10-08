package creational.builder;

/**
 * Builder Pattern - Product
 * Karmaşık nesnelerin adım adım oluşturulmasını sağlar
 */
public class Computer {
    // Zorunlu parametreler
    private String cpu;
    private String ram;

    // Opsiyonel parametreler
    private String storage;
    private String gpu;
    private boolean hasWifi;
    private boolean hasBluetooth;

    private Computer(ComputerBuilder builder) {
        this.cpu = builder.cpu;
        this.ram = builder.ram;
        this.storage = builder.storage;
        this.gpu = builder.gpu;
        this.hasWifi = builder.hasWifi;
        this.hasBluetooth = builder.hasBluetooth;
    }

    @Override
    public String toString() {
        return "Computer:\n" +
                "  CPU: " + cpu + "\n" +
                "  RAM: " + ram + "\n" +
                "  Storage: " + (storage != null ? storage : "Yok") + "\n" +
                "  GPU: " + (gpu != null ? gpu : "Yok") + "\n" +
                "  WiFi: " + (hasWifi ? "Var" : "Yok") + "\n" +
                "  Bluetooth: " + (hasBluetooth ? "Var" : "Yok");
    }

    // Builder sınıfı
    public static class ComputerBuilder {
        // Zorunlu parametreler
        private String cpu;
        private String ram;

        // Opsiyonel parametreler
        private String storage;
        private String gpu;
        private boolean hasWifi;
        private boolean hasBluetooth;

        public ComputerBuilder(String cpu, String ram) {
            this.cpu = cpu;
            this.ram = ram;
        }

        public ComputerBuilder setStorage(String storage) {
            this.storage = storage;
            return this;
        }

        public ComputerBuilder setGpu(String gpu) {
            this.gpu = gpu;
            return this;
        }

        public ComputerBuilder setWifi(boolean hasWifi) {
            this.hasWifi = hasWifi;
            return this;
        }

        public ComputerBuilder setBluetooth(boolean hasBluetooth) {
            this.hasBluetooth = hasBluetooth;
            return this;
        }

        public Computer build() {
            return new Computer(this);
        }
    }
}


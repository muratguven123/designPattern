package structural.proxy;

/**
 * Proxy
 * Gerçek resmi kontrol eder ve lazy loading sağlar
 */
public class ProxyImage implements Image {
    private RealImage realImage;
    private String fileName;

    public ProxyImage(String fileName) {
        this.fileName = fileName;
    }

    @Override
    public void display() {
        if (realImage == null) {
            realImage = new RealImage(fileName);
        }
        realImage.display();
    }
}


/**
 * Subject Interface
 */



package creational.abstractfactory;

public class WindowsButton implements Button {
    @Override
    public void render() {
        System.out.println("Windows stili buton çizildi 🪟");
    }

    @Override
    public void onClick() {
        System.out.println("Windows butonu tıklandı!");
    }
}


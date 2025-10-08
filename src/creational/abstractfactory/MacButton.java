package creational.abstractfactory;

public class MacButton implements Button {
    @Override
    public void render() {
        System.out.println("Mac stili buton çizildi 🍎");
    }

    @Override
    public void onClick() {
        System.out.println("Mac butonu tıklandı!");
    }
}


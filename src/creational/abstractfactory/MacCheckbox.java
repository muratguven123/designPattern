package creational.abstractfactory;

public class MacCheckbox implements Checkbox {
    @Override
    public void render() {
        System.out.println("Mac stili checkbox çizildi ✅");
    }

    @Override
    public void toggle() {
        System.out.println("Mac checkbox durumu değiştirildi!");
    }
}


package creational.abstractfactory;

public class WindowsCheckbox implements Checkbox {
    @Override
    public void render() {
        System.out.println("Windows stili checkbox çizildi ☑️");
    }

    @Override
    public void toggle() {
        System.out.println("Windows checkbox durumu değiştirildi!");
    }
}


package creational.abstractfactory;

/**
 * Abstract Factory Pattern
 * İlişkili nesnelerin ailelerini oluşturmak için kullanılır
 */
public interface GUIFactory {
    Button createButton();
    Checkbox createCheckbox();
}


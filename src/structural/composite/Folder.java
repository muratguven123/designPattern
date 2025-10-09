package structural.composite;

import java.util.ArrayList;
import java.util.List;

/**
 * Composite
 * Klasör sınıfı - içinde dosya ve klasörler bulunabilir
 */
public class Folder implements FileComponent {
    private String name;
    private List<FileComponent> children = new ArrayList<>();

    public Folder(String name) {
        this.name = name;
    }

    public void add(FileComponent component) {
        children.add(component);
    }

    public void remove(FileComponent component) {
        children.remove(component);
    }

    @Override
    public void showDetails() {
        System.out.println("📁 Klasör: " + name);
        for (FileComponent component : children) {
            component.showDetails();
        }
    }

    @Override
    public int getSize() {
        int totalSize = 0;
        for (FileComponent component : children) {
            totalSize += component.getSize();
        }
        return totalSize;
    }
}



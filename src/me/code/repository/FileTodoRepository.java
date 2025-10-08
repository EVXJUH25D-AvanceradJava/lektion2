package me.code.repository;

// Ett oimplementerat exempel på hur en fil-variant kan se ut
public class FileTodoRepository implements ITodoRepository {

    @Override
    public void save() {
        System.out.println("Save to file!");
    }

    @Override
    public void load() {
        System.out.println("Load from file!");
    }

    @Override
    public void delete() {
        System.out.println("Delete file!");
    }

    @Override
    public void update() {
        System.out.println("Delete file!");
    }
}

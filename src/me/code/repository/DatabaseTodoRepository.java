package me.code.repository;

// Ett oimplementerat exempel på hur en databas-variant kan se ut
public class DatabaseTodoRepository implements ITodoRepository{
    @Override
    public void save() {
        System.out.println("Save to database!");
    }

    @Override
    public void load() {
        System.out.println("Load from database!");
    }

    @Override
    public void delete() {
        System.out.println("Delete from database!");
    }

    @Override
    public void update() {
        System.out.println("Update database!");
    }
}

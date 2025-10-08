package me.code.command;

public class ListTodosCommand extends Command {

    public ListTodosCommand() {
        super("list-todos", "List all created todos");
    }

    @Override
    public void execute() {
        System.out.println("List todos!");
    }
}

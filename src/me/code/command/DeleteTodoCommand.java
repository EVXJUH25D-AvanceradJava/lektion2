package me.code.command;

public class DeleteTodoCommand extends Command {
    public DeleteTodoCommand() {
        super("delete-todo", "Remove todos");
    }

    @Override
    public void execute() {
        System.out.println("Delete todo!");
    }
}

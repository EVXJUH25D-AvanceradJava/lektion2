package me.code.command;

// En klass specifikt för create-todo kommandot
// Den overridar 'execute' från bas klassen
public class CreateTodoCommand extends Command {

    // CreateTodoCommand (sub) -> Command (super)
    // CreateTodoCommand (child) -> Command (bas)
    // CreateTodoCommand (child) -> Command (parent)

    // Vi kan hårdkoda namnet och beskrivningen i super-constructorn
    public CreateTodoCommand() {
        super("create-todo", "Create and save a new todo");
    }

    @Override
    public void execute() {
        System.out.println("Create todo!");
    }
}

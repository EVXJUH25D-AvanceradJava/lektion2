package me.code.service;

import me.code.repository.DatabaseTodoRepository;
import me.code.repository.FileTodoRepository;
import me.code.repository.ITodoRepository;

// Vi skulle även kunna göra TodoService till ett interface för att
// kunna återanvända den, och göra den mer flexibel, lik CommandService
public class TodoService {

    // Vi kan enkelt byta implementation genom att
    // kommentera ut varianten vi inte vill använda
    private ITodoRepository todoRepository = new FileTodoRepository();
    //private ITodoRepository todoRepository = new DatabaseTodoRepository();

    // Visar exempel på hur vi hade använt TodoRepository interfacet
    public void createTodo() {
        // Todo todo = new Todo(); // Låtsas att vi vill skapa ett objekt
        todoRepository.save();
    }
}

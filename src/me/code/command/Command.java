package me.code.command;

// En basklass för att representera alla kommandon
// Alla kommandon har ett namn och en beskrivning
// Klassen är också abstract så att man inte kan skapa en
// självstående "Command" utan implementation
public abstract class Command {

    // Dessa är final för att de aldrig ändras
    private final String name;
    private final String description;

    public Command(String name, String description) {
        this.name = name;
        this.description = description;
    }

    // En metod för att exekvera kommandot
    // Den är abstract för att alla kommandon
    // fungerar olika och behöver sina egna funktioner
    // För att tvinga klasserna att implementera den är den 'abstract'
    // Alla kommando klasser overridar den
    public abstract void execute();

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }
}

package me.code.command;

import java.util.ArrayList;
import java.util.Scanner;

// En terminal-implementation av command service interfacet.
// Den hanterar kommandon genom en array list och Scanner (terminal)
public class TerminalCommandService implements ICommandService {

    private final ArrayList<Command> commands;

    public TerminalCommandService() {
        this.commands = new ArrayList<>();
    }

    @Override
    public void start() {
        System.out.println("=== TODO APPLICATION ===");
        System.out.println("Welcome! Choose from the following commands:");
        for (Command command : commands) {
            System.out.println(" " + command.getName() + " - " + command.getDescription());
        }

        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.print("Enter command: ");
            String commandInput = scanner.nextLine();
            if (commandInput.equalsIgnoreCase("exit")) {
                return;
            }

            try {
                executeCommand(commandInput);
            } catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }

    // "Registrerar" ett kommando i servicen, så att den finns
    // och kan användas av användaren
    @Override
    public void registerCommand(Command command) {
        this.commands.add(command);
    }

    // Letar efter rätt kommando att exekvera baserat på user-input
    // Den använder listan som registreras med 'registerCommand'
    @Override
    public void executeCommand(String commandInput) {
        for (Command command : commands) {
            if (command.getName().equalsIgnoreCase(commandInput)) {
                command.execute();
                return;
            }
        }

        System.out.println("No such command was found.");
    }
}

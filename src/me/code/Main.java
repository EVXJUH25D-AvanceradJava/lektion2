package me.code;

import me.code.command.*;
import me.code.inheritance_polymorphism.*;

import java.util.ArrayList;

public class Main {

    // Inheritance
    // Polymorphism
    // Command system
    // Command-Service-Repository med OOP

    public static void main(String[] args) {
        ICommandService commandService = new TerminalCommandService();
        commandService.registerCommand(new CreateTodoCommand());
        commandService.registerCommand(new ListTodosCommand());
        commandService.registerCommand(new DeleteTodoCommand());
        commandService.start();

        ArrayList<Match> matches = generateMatches();

        for (Match match : matches) {
            match.displayMatchStatistics();
            System.out.println("-------------------");
        }
        // matches.add(new Team());
        // matches.add("");
    }

    static ArrayList<Match> generateMatches() {
        ArrayList<Match> matches = new ArrayList<>();

        // Football matches
        matches.add(new FootballMatch(
                new Team("Manchester United"),
                new Team("Liverpool"),
                new Score(2),
                new Score(1)
        ));

        matches.add(new FootballMatch(
                new Team("Barcelona"),
                new Team("Real Madrid"),
                new Score(3),
                new Score(3)
        ));

        // Skiing match
        matches.add(new SkiingMatch(
                new Team[]{new Team("Norway"), new Team("Sweden"), new Team("Finland")},
                new Score[]{new Score(245), new Score(238), new Score(221)}
        ));

        matches.add(new SkiingMatch(
                new Team[]{new Team("Austria"), new Team("Switzerland"), new Team("Italy"), new Team("France")},
                new Score[]{new Score(312), new Score(305), new Score(298), new Score(287)}
        ));

        return matches;
    }
}
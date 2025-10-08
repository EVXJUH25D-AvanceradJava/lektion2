package me.code.inheritance_polymorphism;

// En egen klass för fotbolls matcher som har nödvändig information om just fotboll
// Den ärver ifrån Match för att få med startTime, endTime och displayMatchStatistics
public class FootballMatch extends Match {

    // I fotboll spelar två lag mot varandra
    // och vi lägger den i just 'FootballMatch' för att den är specifik för fotboll
    private Team teamA;
    private Team teamB;

    // Båda lagen har också varsin score
    private Score scoreA;
    private Score scoreB;

    public FootballMatch(Team teamA, Team teamB, Score scoreA, Score scoreB) {
        this.teamA = teamA;
        this.teamB = teamB;
        this.scoreA = scoreA;
        this.scoreB = scoreB;
    }

    // Statistiken visas på ett eget sätt för fotboll genom overriding
    @Override
    public void displayMatchStatistics() {
        System.out.println(teamA.getName() + " " + scoreA.getValue() + " | " + teamB.getName() + " " + scoreB.getValue());
    }
}

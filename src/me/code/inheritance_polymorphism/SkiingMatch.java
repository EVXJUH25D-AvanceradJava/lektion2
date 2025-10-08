package me.code.inheritance_polymorphism;

// En egen klass för skidor matcher som har nödvändig information om just skidor
// Den ärver ifrån Match för att få med startTime, endTime och displayMatchStatistics
public class SkiingMatch extends Match {

    // I skidor tävlar flera lag samtidigt mot varandra
    private Team[] teams;
    // Alla lag har varsin score
    private Score[] scores;

    public SkiingMatch(Team[] teams, Score[] scores) {
        this.teams = teams;
        this.scores = scores;
    }

    // Statistiken visas på ett eget sätt för skidor genom overriding
    @Override
    public void displayMatchStatistics() {
        for (int i = 0; i < teams.length; i++) {
            Team team = teams[i];
            Score score = scores[i];

            System.out.println((i + 1) + ": " + team.getName() + " (" + score.getValue() + ")");
        }
    }
}

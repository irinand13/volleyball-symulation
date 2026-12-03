import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;


/**
 * Klasa reprezentujaca turniej siatkowki
 */
public class VolleyballTournament implements Tournament{

    /** Lista druzyn w turnieju */
    ArrayList<Team> teams = new ArrayList<>();

    /** Lista rozegranych meczy */
    ArrayList<Match> matches = new ArrayList<>();

    /** Lista meczy polfinalowych */
    ArrayList<Match> semiFinalMatches = new ArrayList<>();

    /** Mecz finaowy */
    private Match finalMatch;


    /**
     * Tworzy mecze na poczatku turnieju
     */
    @Override
    public void createMatches() {
        Collections.shuffle(teams);
        matches.add(new Match(teams.get(0), teams.get(1)));
        matches.add(new Match(teams.get(2), teams.get(3)));
        matches.add(new Match(teams.get(4), teams.get(5)));
        matches.add(new Match(teams.get(6), teams.get(7)));
        System.out.println("Matches created:");
    }


    /**
     * Rozpoczyna turniej
     * Przygotowuje plik do zapisywania statystyki
     * Sprawdza liczbę druzyn
     * Rozgrywa mecze
     */
    @Override
    public void startTournament() {
        prepareFile();
        prepareFilePlayers();


        if(teams.size() < 8){
            System.out.println("There are no enough teams to play");
            return;
        }


        System.out.println("---------------------------");
        System.out.println("Starting tournament...");
        createMatches();
        for(int i = 0; i < matches.size(); i++){
            System.out.println();
            System.out.println("Starting match #" + (i + 1));
            matches.get(i).playMatch();
        }

        System.out.println("---------------------------");
        System.out.println("Starting semi final...");
        createSemiFinalMatches();

        System.out.println("---------------------------");
        System.out.println("Final");
        finalMatches();


    }


    /**
     * Tworzy mecze polfinalowe i rozgrywa je
     */
    @Override
    public void createSemiFinalMatches() {
        ArrayList<Team> winners = new ArrayList<>();

        for(Match m : matches){
            Team winner = m.getWinner();
            winners.add(winner);
        }

        Collections.shuffle(winners);
        semiFinalMatches.add(new Match(winners.get(0), winners.get(1)));
        semiFinalMatches.add(new Match(winners.get(2), winners.get(3)));
        System.out.println("SemiFinal Matches created: ");
        matches.addAll(semiFinalMatches);

        for(Match m : semiFinalMatches){
            m.playMatch();
        }

    }


    /**
     * Z polfinalow wybiera zwyciezcow i dodaje ich do listy finalistow
     * Tworzy mecz koncowy pomiedzy finalistami i rozgrywa go
     */
    @Override
    public void finalMatches() {
        ArrayList<Team> finalists = new ArrayList<>();


        for(Match m : semiFinalMatches){
            finalists.add(m.getWinner());
        }

        if (finalists.size() < 2) {
            System.out.println("Teams size is less than 2");
            return;
        }

        finalMatch = new Match(finalists.get(0), finalists.get(1));
        finalMatch.playMatch();
    }


    /**
     * Przygotowuje plik do zapisywania statystyki i wynikow z meczu
     */
    public void prepareFile() {
        try (PrintWriter pw = new PrintWriter("statistics.csv")) {
            pw.println("Match,Team,Set1,Set2,Set3,Attacks,Blocks,Receives,Saves,Winner");
        } catch (IOException e) {
            System.out.println("Error while creating results.csv: " + e.getMessage());
        }
    }


    /**
     * Zapisuje parametry zawodnikow do pliku
     */
    public void prepareFilePlayers() {
        try (PrintWriter pw = new PrintWriter("PlayersParametres.csv")) {
        } catch (IOException e) {
            System.out.println("Error while creating PlayersParametrs.csv: " + e.getMessage());
        }
    }



    /**
     * dodaje druzyne do turnieju
     * @param team druzyna do dodania
     */
    public void addTeam(Team team){
        teams.add(team);
    }

}

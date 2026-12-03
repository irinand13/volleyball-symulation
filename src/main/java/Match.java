import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Random;


/**
 * Klasa reprezentujaca mecz pomiedzy dwoma druzynami
 */
public class Match {

    /** Pierwsza druzyna*/
    private Team team1;

    /** Druga druzyna */
    private Team team2;

    /** Punkty z meczu dla druzyny jeden */
    private int setPoints1=0;

    /** Punkty z meczu dla druzyny dwa */
    private int setPoints2=0;

    /** Druzyna, ktora wygrala mecz */
    private Team winner;

    /** Druzyna serwujaca */
    private Team startTeam;

    /** Lista rozegranych setow */
    private ArrayList<Set> sets=new ArrayList<>();

    Random random = new Random();



    /**
     * Tworzymy mecz
     * @param team1 druzyna 1
     * @param team2 druzyna 2
     */
    public Match(Team team1, Team team2) {
        this.team1 = team1;
        this.team2 = team2;
    }


    /**
     * Zwieksza punkty w secie dla druzyny 1
     */
    public void increaseSetPoints1() {
        setPoints1++;
    }


    /**
     * Zwieksza punkty w secie dla druzyny 2
     */
    public void increaseSetPoints2() {
        setPoints2++;
    }


    /**
     * Reprezentuje rozegranie meczu
     * Zapisuje parametry zawodnikow do pliku
     * Wykonuje rozegranie 3 setow
     * Wypisuje zwyciezce z kazdego seta oraz calego meczu
     */
    public void playMatch() {
        team1.savePlayersParametersToFile();
        team2.savePlayersParametersToFile();

        System.out.println();
        System.out.println("==============================================================");
        System.out.println("Begin match between " + team1.getName() + " and " + team2.getName());


        startTeam = ( random.nextInt(2)==0 ) ? team1 : team2; //wybiera drużynę do serwisu

        while(!isMatchOver()){     //wykonuje rozegranie setów dopóki mecz nie zostanie zakonczony
            Set set=new Set(team1,team2,startTeam);
            addSet(set);
            set.playSet();
            if(set.getSetWinner()==team1) increaseSetPoints1();
            else if(set.getSetWinner()==team2) increaseSetPoints2();
            startTeam = (startTeam == team1) ? team2 : team1;  //zmienia drużynę serwującą dla nowego setu
        }

        getWinner();

        System.out.println("Match end with score for sets " + setPoints1 + " - " + setPoints2);
        System.out.println("Winner is " + winner.getName());

        updatesAfterMatch();

    }


    /**
     * Sprawdza czy mecz jest zakonczony
     * @return prawda jezeli set=3
     *         flasz jezeli ilosc setow jest mniejsza niz 3
     */
    public boolean isMatchOver(){
        return (sets.size() == 3 );
    }


    /**
     * Zmienia parametry zawodnikow po rozegranym meczu
     * Zapisuje wyniki do pliku
     */
    public void updatesAfterMatch(){
        if(isMatchOver()) {

            team1.updateEnergyForTeam();
            team2.updateEnergyForTeam();



            if(winner==team1) {
                team1.increaseMoraleForTeam();
                team2.decreaseMoraleForTeam();
            }else {
                team2.increaseMoraleForTeam();
                team1.decreaseMoraleForTeam();
            }

            team1.teamRest();
            team2.teamRest();
            saveResultsToFile();
        }
    }


    /**
     * Sprawdza czy mecz zostal zakonczony i ustawia wygrana druzyne
     * @return zwyciezca z seta
     */
    public Team getWinner(){

        if(!isMatchOver()) return null;

        if(setPoints1 > setPoints2)winner = team1;
        else winner = team2;

        return winner;
    }


    /**
     * tworzy plik i zapisuje wyniki meczy oraz statystyke dla kazdej druzyny
     */
    public void saveResultsToFile() {
        try (FileWriter fw = new FileWriter("statistics.csv", true);
             PrintWriter pw = new PrintWriter(fw)) {

            //zapisujemy wyniki z 3 setów dla każdej drużyny
            int set1t1 = sets.get(0).getScore1();
            int set1t2 = sets.get(0).getScore2();
            int set2t1 = sets.get(1).getScore1();
            int set2t2 = sets.get(1).getScore2();
            int set3t1 = sets.get(2).getScore1();
            int set3t2 = sets.get(2).getScore2();

            String matchName = team1.getName() + " vs " + team2.getName();

            pw.printf("%s,%s,%d,%d,%d,%d,%d,%d,%d,%s\n",
                    matchName,
                    team1.getName(),
                    set1t1, set2t1, set3t1,
                    team1.getAttacks(), team1.getBlocks(), team1.getReceives(), team1.getSaves(),
                    (winner == team1) ? "YES" : "NO"
            );

            pw.printf("%s,%s,%d,%d,%d,%d,%d,%d,%d,%s\n",
                    matchName,
                    team2.getName(),
                    set1t2, set2t2, set3t2,
                    team2.getAttacks(), team2.getBlocks(), team2.getReceives(), team2.getSaves(),
                    (winner == team2) ? "YES" : "NO"
            );

        } catch (IOException e) {
            System.out.println("Error writing results to file: " + e.getMessage());
        }
    }


    /**
     * dodaje sety do listy w meczu
     * @param set do dodania
     */
    public void addSet(Set set){
        sets.add(set);
    }

}


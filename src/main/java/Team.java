import java.awt.*;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Random;

/**
 * Klasa reprezentujaca druzyne
 */
public class Team {

    /** Nazwa druzynt */
    private String name;

    /** Lista wszystkich zawodnikow druzyny*/
    private ArrayList<Player> allPlayers = new ArrayList<>();

    /** Lista zawodnikow ktorzy graja na boisku */
    private ArrayList<Player> playersOnTheField = new ArrayList<>();

    /** Ilosc udanych atakow*/
    private int attacks = 0;

    /** Ilosc udanych blokow*/
    private int blocks = 0;

    /** Ilosc udanych ratunkow pilki*/
    private int saves = 0;

    /** Ilosc udanych przyjec*/
    private int receives = 0;


    /**
     * Tworzymy druzyne
     * @param name  nazwa druzyny
     */
    public Team(String name) {
        this.name = name;
    }


    public String getName() {
        return name;
    }
    public int getAttacks() {
        return attacks;
    }
    public int getBlocks() {
        return blocks;
    }
    public int getSaves() {
        return saves;
    }
    public int getReceives() {
        return receives;
    }
    public ArrayList<Player> getPlayers() {
        return allPlayers;
    }



    /**
     * Zwieksza ilosc udanych atakow druzyny
     */
    public void increaseAttacks() {
        this.attacks++;
    }


    /**
     * Zwieksza ilosc udanych blokow druzyny
     */
    public void increaseBlocks() {
        this.blocks++;
    }


    /**
     * Zwieksza ilosc udanych ratunkow pilki wykonanych przez libero
     */
    public void increaseSaves() {
        this.saves++;
    }


    /**
     * Zwieksza ilosc udanych przyjec wykonanych przez przyjmujacego
     */
    public void increaseReceives() {
        this.receives++;
    }



    /**
     * Zmienia wartosci energii dla wszystkich graczy
     */
    public void updateEnergyForTeam(){
        for(Player player : playersOnTheField){
          player.changeEnergyAfterGame();
        }
    }


    /**
     * Zwieksza morale wszystkich zawodnikow na boisku po wygranym meczu
     */
    public void increaseMoraleForTeam(){
        for(Player player : playersOnTheField){
            player.increaseMorale();
        }
    }


    /**
     * Zmniejsza morale wszystkich zawodnikow na boisku po przegranym meczu
     */
    public void decreaseMoraleForTeam(){
        for(Player player : playersOnTheField){
            player.decreaseMorale();
        }
    }


    /**
     * Wybiera 7 osob do skladu meczowego
     *
     */
    public void choosePlayersForTheGame() {

        playersOnTheField.clear();

        int countOfReceiver = 0;
        int countofBlocker = 0;
        int countOfLibero = 0;
        int countOfAttacker = 0;
        int countOfSetter = 0;


        for (Player player : allPlayers) {
            if (player instanceof Attacker && countOfAttacker == 0) {
                playersOnTheField.add(player);
                countOfAttacker++;
            } else if (player instanceof Receiver && countOfReceiver < 2) {
                playersOnTheField.add(player);
                countOfReceiver++;
            } else if (player instanceof Blocker && countofBlocker < 2) {
                playersOnTheField.add(player);
                countofBlocker++;
            } else if (player instanceof Libero && countOfLibero == 0) {
                playersOnTheField.add(player);
                countOfLibero++;
            } else if (player instanceof Setter && countOfSetter == 0) {
                playersOnTheField.add(player);
                countOfSetter++;
            }

            if(playersOnTheField.size() >= 7) break;

        }
    }


    /** Sprawdza czy sa kontuzjowane zawodniki i nastepnie usuwa go ze skladu meczowego
     *  Nastepnie dodaje nowego zawodnika z listy wszystkich zawodnikow
     *
     */
    public void changeInjuredPlayer(Player player){
        playersOnTheField.remove(player);

            for(Player change : allPlayers) {
                if (player.getClass() == change.getClass()
                        && !change.isInjured()
                        && !playersOnTheField.contains(change)) {
                    playersOnTheField.add(change);

                    System.out.println("Player " + player.getName() + " has been changed to " + change.getName());
                    break;
                }

            }

    }




    /**
     * Wybiera losowo zawodnika oprocz libero z druzyny serwujacej
     * @return server serwujacego do gry
     */
    public Player getServePlayer(){
        Random rand = new Random();

        int index = rand.nextInt(playersOnTheField.size());
        while(playersOnTheField.get(index) instanceof Libero) {
            index = rand.nextInt(playersOnTheField.size());
        }
        return playersOnTheField.get(index);
    }


    /**
     * Szuka libero w skladzie druzyny przyjmujacej dla zagranie w secie
     * @return libero libero do gry
     */
    public Libero getReceiveLibero() {
        for (Player player : playersOnTheField) {
            if (player instanceof Libero) {
                return (Libero) player;
            }
        }
        return null;
    }


    /**
     * Szuka rozgrywajacego w skladzie druzyny przymujacej dla zagrania w secie
     * @return setter rozgrywajacy do dodania
     */
    public Setter getReceiveSetter() {
        for (Player player : playersOnTheField) {
            if (player instanceof Setter) {
                return (Setter) player;
            }
        }
        return null;
    }


    /**
     * Szuka atakujacego w skladzie druzyny przymujacej dla zagrania w secie
     * @return attacker atakujacy do dodania
     */
    public Attacker getReceiveAttacker() {
        for (Player player : playersOnTheField) {
            if (player instanceof Attacker) {
                return (Attacker) player;
            }
        }
        return null;
    }

    /**
     * Losowo wybiera jednego przyjmujacego sposrod 2 dla wykonania przyjecia
     * @return receiver przyjmujacy do dodania
     */
    public Receiver getReceiveReceiver() {
        ArrayList<Player> receivers = new ArrayList<>();
        Random rand = new Random();

        for (Player player : playersOnTheField) {
            if (player instanceof Receiver) {
                receivers.add(player);
            }
        }

        int index = rand.nextInt(receivers.size());
        return (Receiver) receivers.get(index);
    }


    /**
     * Losowo wybiera jednego blokującego sposrod 2 dla wykonania bloku
     * @return Blocker blokujacy do dodania
     */
    public Blocker getServeBlocker() {
        ArrayList<Player> blockers = new ArrayList<>();
        Random rand = new Random();

        for (Player player : playersOnTheField) {
            if (player instanceof Blocker) {
                blockers.add(player);
            }
        }

        int index = rand.nextInt(blockers.size());
        return (Blocker) blockers.get(index);
    }


    /**
     * Dodaje graczy do listy z zawodnikami
     * @param player gracz do dodania
     */
    public void addPlayer(Player player) {
        allPlayers.add(player);
    }


    /**
     * wyswietla wszystkich zawodnikow, grajacych na boisku
     */
    public void showPlayersOnTheField() {
        for (Player player : playersOnTheField) {
            System.out.println(player.getName() + " " + player.getEnergy() + " " + player.getMorale());
        }
    }


    /**
     * Zwieksza energie calej drużyny po odpoczynku
     */
    public void teamRest(){
        for (Player p : playersOnTheField) {
            p.rest();
        }
    }

    /**
     * Zapisuje parametry zawodnikow do pliku
     */
    public void savePlayersParametersToFile() {
        try (FileWriter fw = new FileWriter("PlayersParametres.csv", true);
             PrintWriter pw = new PrintWriter(fw)) {

            pw.println("Team: " + this.getName());
            pw.println("PlayerName,Morale,Energy,Skill,IsInjured");
            for (Player p : playersOnTheField) {
                pw.printf("%s,%d,%d,%d,%b\n",
                        p.getName(),
                        p.getMorale(),
                        p.getEnergy(),
                        p.getSkill(),
                        p.isInjured());
            }
            pw.println();

        } catch (IOException e) {
            System.out.println("Error writing player parameters: " + e.getMessage());
        }
    }

}

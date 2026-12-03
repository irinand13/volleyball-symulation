

/**
 * Klasa reprezentujaca set
 */
public class Set {

    /** Druzyna 1*/
    private Team team1;

    /** Druzyna 2*/
    private Team team2;

    /** Druzyna , ktora wygrala set */
    private Team setWinner;

    /** Punkty z seta dla druzyny 1*/
    private int score1;

    /** Punkty z seta dla druzyny 2*/
    private int score2;

    /** Maksymalna ilosc punktow dla wygrania seta*/
    private int maxScore = 25;

    /** Minimalna roznica punkowa */
    private int difference = 2;

    /** Druzyna serwujaca*/
    private Team serveTeam;

    /** Druzyna przyjmujaca*/
    private Team receiveTeam;

    /** Srednia wartosc dla udanej akcji*/
    private int averageValue = 70;

    /** Srednia wartosc dla perfekcyjnego ataku*/
    private int valueForGoodAttack = 70;


    /**
     * Tworzymy set pomiedzy 2 druzynami
     * @param team1 druzyna 1
     * @param team2 druzyna 2
     * @param startTeam serwujaca druzyna
     */
    public Set(Team team1, Team team2, Team startTeam) {
        this.team1 = team1;
        this.team2 = team2;
        this.score1 = 0;
        this.score2 = 0;
        this.serveTeam = startTeam;
        this.receiveTeam = (startTeam == team1) ? team2 : team1;
    }



    public Team getSetWinner() {
        return setWinner;
    }

    public int getScore1() {
        return score1;
    }

    public int getScore2() {
        return score2;
    }

    public Team getServeTeam() {
        return serveTeam;
    }

    public Team getReceiveTeam() {
        return receiveTeam;
    }


    /**
     * Rozegranie jednego seta
     * Wykonuje zdobycie punktow, dopoki set sie nie skonczy
     * Ustawia zwyciezce seta i wypisuje wyniki
     */
    public void playSet() {
        System.out.println();
        System.out.println("Begin the set for " + team1.getName() + " and  " + team2.getName());

        while (!isSetFinished()) winPoints();

        if (score1 > score2) setWinner = team1;
        else if (score2 > score1) setWinner = team2;

        if (isSetFinished()) {
            System.out.println("The result is: " + score1 + " - " + score2);
            System.out.println("The winner of the set is: " + setWinner.getName());
        }
    }


    /**
     * Sprawdza czy set jest zakonczony
     * @return True jezeli jedna zdobyla conajmniej 25 punktow i roznica pomiedzy stanowi 2
     */
    public boolean isSetFinished() {
        return ((score1 >= maxScore || score2 >= maxScore)
                && Math.abs(score1 - score2) >= difference);
    }


    /**
     * Poczatek zdobycia punktow podczas seta
     * Dodatkowo sprawdza przed serwisem, czy set nie zostal zakonczony
     * Ustawia serwujacego zawodnika i wykonuje serwis
     * wykonuje zagranie pilki, dopoki jedna druzyna nie otzyma punkt
     */
    public void winPoints() {

        if (isSetFinished()) return;

        Player servePlayer = serveTeam.getServePlayer();
        double serve = servePlayer.serve();

        if(serve < averageValue) {
            updateScore(receiveTeam);
            if (isSetFinished()) return;
            changeTeam();
            return;
        }

        boolean isPointScore = false;

        while(!isPointScore) {
            isPointScore = playing();
            if (isSetFinished()) return;
            if(!isPointScore) {
                changeTeam();
            }
        }

    }


    /**
     * Rozegranie po serwisie
     * Ustawia przyjmujacego, ktory wykonuje przyjecie
     * Sprawdza czy udane, czy nie.Nastepnie zmienia wyniki lub kontynuje rozegranie
     * @return doSave, jesli przyjecie bylo nieudane
     *         doSet, jesli przyjecie bylo udane
     */
    public boolean playing() {
        Receiver receiver = receiveTeam.getReceiveReceiver();
        double receive = receiver.play();


        if(receive < averageValue) {
            return doSave() ;
        }
        receiveTeam.increaseReceives(); //zwiększa ilość przyjęć dla drużyny
        receiver.injurePlayer(); //próbuje kontuzjować zawodnika
        if(receiver.isInjured()) receiveTeam.changeInjuredPlayer(receiver);//zmiana kontuzjowanego zawodnika
        return doSet();
    }


    /**
     *
     * Wykonuje probe uratowac pilke przez ustawionego libero
     * Sprawdza czy proba byla udana czy nie.
     * @return false, jesli libero nie uratowal pilki
     *         doAttack, jesli proba byla udana
     */
    public boolean doSave(){
        Libero libero = receiveTeam.getReceiveLibero();
        double save = libero.play();


        if (save < averageValue) {
            updateScore(serveTeam);
            return false;
        }
        receiveTeam.increaseSaves(); //zwiększa ilość udanych prób uratować piłkę
        libero.injurePlayer();
        if(libero.isInjured()) receiveTeam.changeInjuredPlayer(libero);
        return doAttack();
    }


    /**
     * Ustawia atakujacego dla jednej druzyny  i blokujacego dla drugiej
     * Wykonuje atak i blok
     * Sprawdza czy atak i blok byly udane
     * @return true,jesli zostal zdobyty punkt
     *         false, jesli punkt nie zostal zdobyty
     */
    public boolean doAttack(){
        Attacker attacker = receiveTeam.getReceiveAttacker();
        Blocker blocker = serveTeam.getServeBlocker();


        double attack = attacker.play();
        double block = blocker.play();

        attacker.injurePlayer();
        blocker.injurePlayer();

        if(attacker.isInjured()) receiveTeam.changeInjuredPlayer(attacker);
        if(blocker.isInjured()) serveTeam.changeInjuredPlayer(blocker);

        if(block >= averageValue) {
            updateScore(serveTeam);
            serveTeam.increaseBlocks(); //zwiększa ilość udanych bloków
            return true;
        } else if (attack < valueForGoodAttack){
            updateScore(serveTeam);
            return true;
        } else if (attack >= valueForGoodAttack) {
            updateScore(receiveTeam);
            receiveTeam.increaseAttacks(); //zwiększa ilość udanych ataków
            return true;
        }else {
            return false;
        }

    }


    /**
     * Ustawia rozgrywajacego
     * Wykonuje wystawe
     * Sprawdza czy wystawa jest udana
     * @return true, jesli wystawa byla nieudana
     *         doAttack, jesli wystawa byla udana
     */
    public boolean doSet(){
        Setter setter = receiveTeam.getReceiveSetter();
        double set = setter.play();

        setter.injurePlayer();
        if(setter.isInjured()) receiveTeam.changeInjuredPlayer(setter);

        if(set < averageValue) {
            updateScore(serveTeam);
            return true;
        } else {
            return doAttack();
        }

    }


    /**
     * Zmienia wyniki seta dla druzyny
     * Sprawdza czy druzyna serowala,nastepnie zmienia lub zostawia serwujaca druzyne
     * @param team druzyna ktora, zdobyla punkt
     */
    public void updateScore(Team team){

        if(team.equals(team1)) score1++;
        else score2++;

        if(team != serveTeam)changeTeam();
    }


    /**
     * Zmienia miejscami druzyne serwujaca oraz przyjmujaca
     */
    public void changeTeam(){
        Team tempTeam = serveTeam;
        serveTeam = receiveTeam;
        receiveTeam = tempTeam;
    }

}


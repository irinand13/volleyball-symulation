import java.util.Random;

/**
 * Klasa reprezentujaca gracza zespolu
 */
public abstract class Player {

    /** Imie zawodnika */
    private String name;

    /** Morale zawodnika */
    private int morale;

    /** Energia zawodnika */
    private int energy;

    /** Umiejetnosci zawodnika */
    private int skill;

    /** Kontuzja zawodnika */
    private boolean isInjured = false;

    /** Prawdopodobienstwo kontuzji */
    private double injuredIndex = 0.0005;

    protected final Random random = new Random();

    /**
     * Tworzymy gracza z parametrami
     * @param name   imie gracza
     * @param morale poziom morale
     * @param energy poziom energii
     * @param skill  umiejetnosci gracza
     */
    public Player(String name, int morale, int energy, int skill) {
        this.name = name;
        this.morale = morale;
        this.energy = energy;
        this.skill = skill;
    }


    public String getName() {
        return name;
    }
    public int getMorale() {
        return morale;
    }
    public int getEnergy() {
        return energy;
    }
    public int getSkill() {
        return skill;
    }
    public boolean isInjured() {
        return isInjured;
    }


    /**
     * Abstrakcyjna metoda, ktora wykonuje zagranie pilki
     * @return wartosc liczbowa
     */
    public abstract double play();


    /**
     * Metoda wykonuje serwis gracza na podstawie parametrow (energia,umiejetnosci i morale zawodnika)
     * @return wartosc double, ktora wskazuje na skutecznosc serwisu
     */
    public double serve(){
        double randomFactor = random.nextInt(51) * 0.3;
        double impactOfEnergy = getEnergy() * 0.2;
        double impactOfMorale = getMorale() * 0.3;
        double impactOfSkill = getSkill() * 0.5;

        return impactOfSkill + impactOfEnergy + impactOfMorale - randomFactor;
    }


    /**
     * Metoda odnawia energie gracza
     */
    public void rest(){
        this.energy += random.nextInt(20);
        if (energy > 100) this.energy = 100;
    }


    /**
     * Zmniejsza energie zawodnika po meczu
     */
    public void changeEnergyAfterGame(){
        this.energy -= random.nextInt(10);
    }


    /**
     * Zwieksza morale zawodnika po wygranym meczu
     */
    public void increaseMorale(){
        this.morale += 10;
        if(morale > 100) this.morale = 100;
    }


    /**
     * Zmniejsza morale zawodnika po przegranym meczu
     */
    public void decreaseMorale(){
        this.morale -= 10;
        if(morale < 0) this.morale = 0;
    }


    /**
     * Robi probe kontuzji zawodnika podczas rozegrania pilki
     */
    public void injurePlayer(){

        double rand = random.nextDouble();

        if(rand < injuredIndex){
            this.isInjured = true;
            System.out.println(getName() + " is injured. ");
        }

    }

}
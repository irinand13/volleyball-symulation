
/**
 * Klasa reprezentujaca libero
 */
public class Libero extends Player {

    /** Szybkosc poruszania sie za pilka */
    private int speed;

    /**
     * Tworzymy libero
     * @param name    imie gracza
     * @param morale  poziom morale
     * @param energy  poziom energii
     * @param skill   umiejętnosci gracza
     * @param speed   szybkosc gracza
     */
    public Libero(String name, int morale, int energy, int skill, int speed) {
        super(name, morale, energy, skill);
        this.speed = speed;
    }


    /**
     * Wykonuje bieg za pilka na podstawie parametrow (szybkosc,energia,morale oraz umiętnosci)
     * @return wartosc double, ktora wskazuje na skutecznosc ratowania pilki
     */
    @Override
    public double play() {
        double randomFactor = random.nextInt(51) * 0.3;
        double impactOfSpeed = speed * 0.3;
        double impactOfEnergy = getEnergy() * 0.2;
        double impactOfMorale = getMorale() * 0.1;
        double impactOfSkill = getSkill() * 0.4;


        return impactOfSpeed + impactOfEnergy + impactOfMorale + impactOfSkill - randomFactor;
    }

}
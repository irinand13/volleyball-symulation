

/**
 * Klasa reprezentujaca rozgrywajacego
 */
public class Setter extends Player {

    /** Precyzja wystawy */
    private int setAccuracy;

    /**
     * Tworzymy rozgrywajacego
     * @param name  imie gracza
     * @param morale  poziom morale
     * @param energy  poziom energii
     * @param skill   umiejetnosci gracza
     * @param setAccuracy  precyzja wystawy gracza
     */
    public Setter(String name, int morale, int energy, int skill, int setAccuracy ) {
        super(name, morale, energy, skill);
        this.setAccuracy = setAccuracy;
    }


    /** Wykonuje wystawe na podstawie parametrow (precyzji wystawy,energii,morale i umiejetnosci).
     * @return wartosc double, ktora wskazuje na skutecznosc wystawy
     */
    @Override
    public double play() {
        double randomFactor = random.nextInt(51) * 0.3;
        double impactOfSetAccuracy = setAccuracy * 0.3;
        double impactOfEnergy = getEnergy() * 0.2;
        double impactOfMorale = getMorale() * 0.1;
        double impactOfSkill = getSkill() * 0.4;


        return impactOfSetAccuracy + impactOfEnergy + impactOfMorale + impactOfSkill - randomFactor;
    }

}
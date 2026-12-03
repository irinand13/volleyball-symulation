
/**
 * Klasa reprezentująca blokujacego
 */
public class Blocker extends Player {

    /** Wysokosc bloku gracza */
    private int blockHeight;


    /**
     * Tworzymy blokujacego
     * @param name    imie gracza
     * @param morale  poziom morale
     * @param energy  poziom energii
     * @param skill   umiejetnosci gracza
     * @param blockHeight  wysokosc bloku gracza
     */
    public Blocker(String name, int morale, int energy, int skill, int blockHeight) {
        super(name, morale, energy, skill);
        this.blockHeight = blockHeight;
    }


    /**
     * Wykonuje blok na podstawie parametrow (wysokosc bloku,energii,morale i umiętnosci)
     * @return wartosc double, ktora wskazuje na skutecznosc bloku
     */
    @Override
    public double play() {
        double randomFactor = random.nextInt(51) * 0.3;
        double impactOfBlockHeight = blockHeight * 0.3;
        double impactOfEnergy = getEnergy() * 0.2;
        double impactOfMorale = getMorale() * 0.1;
        double impactOfSkill = getSkill() * 0.4;


        return impactOfBlockHeight + impactOfEnergy + impactOfMorale + impactOfSkill - randomFactor;
    }

}
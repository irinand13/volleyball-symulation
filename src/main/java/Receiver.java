import java.util.Random;


/** Klasa reprezentujaca przyjmujacego
 */
public class Receiver extends Player {

    /** Precyzja przyjecia */
    private int receiveAccuracy;

    /**
     * Tworzymy przyjmujacego
     * @param name    imie gracza
     * @param morale  poziom morale
     * @param energy  poziom energii
     * @param skill   umiejetnosci gracza
     * @param receiveAccuracy  precyzja przyjecia gracza
     */
    public Receiver(String name, int morale, int energy, int skill, int receiveAccuracy) {
        super(name, morale, energy, skill);
        this.receiveAccuracy = receiveAccuracy;
    }


    /**
     * Wykonuje przyjecie na podstawie parametrow (precyzji przyjecia, energii, morale i umiejetnosci)
     * @return wartosc double ktora wskazuje na skutecznosc przyjecia
     */
    @Override
    public double play() {
        double randomFactor = random.nextInt(51) * 0.3;
        double impactOfReceiveAccuracy = receiveAccuracy * 0.3;
        double impactOfEnergy = getEnergy() * 0.2;
        double impactOfMorale = getMorale() * 0.1;
        double impactOfSkill = getSkill() * 0.4;


        return impactOfReceiveAccuracy + impactOfEnergy + impactOfMorale + impactOfSkill - randomFactor;
    }

}


/**
 * Klasa reprezentujaca attakujacego
 */
public class Attacker extends Player {
    /** Moc ataku gracza */
    private int attackPower;

    /**
     * Tworzymy atakujacego
     * @param name    imie gracza
     * @param morale  poziom morale
     * @param energy  poziom energii
     * @param skill   umiejętności gracza
     * @param attackPower  moc ataku gracza
     */
    public Attacker(String name, int morale, int energy, int skill, int attackPower) {
        super(name, morale, energy, skill);
        this.attackPower = attackPower;
    }


    /**
     * Wykonuje attak na podstawie parametrow (sila ataku,energia,morale oraz umiejetnosci)
     * @return wartosc double, ktora wskazuje na skutecznosc ataku
     */
    @Override
    public double play() {
        double randomFactor = random.nextInt(51) * 0.3;
        double impactOfAttackPower = attackPower * 0.3;
        double impactOfEnergy = getEnergy() * 0.2;
        double impactOfMorale = getMorale() * 0.1;
        double impactOfSkill = getSkill() * 0.4;

        return impactOfAttackPower + impactOfEnergy + impactOfMorale + impactOfSkill - randomFactor;
    }
}

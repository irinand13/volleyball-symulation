/**
 * Interfeis turnieju
 */
public interface Tournament {

    /** metoda do tworzenia pierwszych 4 meczy*/
    void createMatches();

    /** metoda zaczna turniej */
    void startTournament();

    /** metoda do tworzenia meczy polfinalowych*/
    void createSemiFinalMatches();

    /** metoda tworzy mecz finalowy*/
    void finalMatches();

}

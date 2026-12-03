import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class matchTest {

    @Test
    public void testIsMatchOver(){
        Team team1 = new Team("team1");
        Team team2 = new Team("team2");
        Match match = new Match (team1, team2);

        assertFalse(match.isMatchOver());

        match.addSet(new Set(team1,team2,team1));
        match.addSet(new Set(team1,team2,team2));
        match.addSet(new Set(team1,team2,team1));

        assertTrue(match.isMatchOver());

    }


    @Test
     public void testGetWinner(){
        Team team1 = new Team("team1");
        Team team2 = new Team("team2");
        Match match = new Match (team1, team2);

        Set set1 = new Set (team1,team2,team1);
        Set set2 = new Set (team2,team1,team2);
        Set set3 = new Set (team2,team1,team1);
        match.addSet(set1);
        match.addSet(set2);
        match.addSet(set3);

        match.increaseSetPoints1();
        match.increaseSetPoints2();
        match.increaseSetPoints1();
        Team winner = match.getWinner();
        assertTrue(winner == team1);

    }


}

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.HashSet;

import static org.junit.jupiter.api.Assertions.*;

public class setTest {
    Team team1 = new Team("Team 1");
    Team team2 = new Team("Team 2");

    @BeforeEach
    public void setUp() throws Exception {

        team1.addPlayer(new Attacker("A1", 67,79,86,66));
        team1.addPlayer(new Receiver("R1", 67,79,86,66));
        team1.addPlayer(new Blocker("B1", 67,79,86,66));
        team1.addPlayer(new Blocker("B2", 67,79,86,66));
        team1.addPlayer(new Libero("L1", 67,79,86,66));
        team1.addPlayer(new Setter("S1", 67,79,86,66));
        team1.addPlayer(new Receiver("R2", 67,79,86,66));
        team1.addPlayer(new Attacker("A2", 67,79,86,66));
        team1.addPlayer(new Receiver("R3", 67,79,86,66));
        team1.addPlayer(new Blocker("B3", 67,79,86,66));
        team1.addPlayer(new Blocker("B4", 67,79,86,66));
        team1.addPlayer(new Libero("L2", 67,79,86,66));
        team1.addPlayer(new Setter("S2", 67,79,86,66));
        team1.addPlayer(new Receiver("R4", 67,79,86,66));


        team2.addPlayer(new Attacker("a1", 67,79,86,66));
        team2.addPlayer(new Receiver("r1", 67,79,86,66));
        team2.addPlayer(new Blocker("b1", 67,79,86,66));
        team2.addPlayer(new Blocker("b2", 67,79,86,66));
        team2.addPlayer(new Libero("l1", 67,79,86,66));
        team2.addPlayer(new Setter("s1", 67,79,86,66));
        team2.addPlayer(new Receiver("r2", 67,79,86,66));
        team2.addPlayer(new Attacker("a2", 67,79,86,66));
        team2.addPlayer(new Receiver("r3", 67,79,86,66));
        team2.addPlayer(new Blocker("b3", 67,79,86,66));
        team2.addPlayer(new Blocker("b4", 67,79,86,66));
        team2.addPlayer(new Libero("l2", 67,79,86,66));
        team2.addPlayer(new Setter("s2", 67,79,86,66));
        team2.addPlayer(new Receiver("r4", 67,79,86,66));
        team1.choosePlayersForTheGame();
        team2.choosePlayersForTheGame();
    }

    @Test
    public void testSetWinner() {
        Set set  = new Set(team1,team2,team1);
        set.playSet();
        assertNotNull(set.getSetWinner());
        System.out.println(set.getSetWinner().getName());
    }

    @Test
    public void testChangeTeam(){
        Set set  = new Set(team1,team2,team1);
        set.changeTeam();
        assertEquals(team2, set.getServeTeam());
        assertEquals(team1, set.getReceiveTeam());
    }

    @Test
    public void testSetScore() {
        Set set  = new Set(team1,team2,team1);

        for(int i=0; i<25; i++) set.updateScore(team1);
        for (int i=0; i<23; i++) set.updateScore(team2);

        assertTrue(set.isSetFinished());
    }
}

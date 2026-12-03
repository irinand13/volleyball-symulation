import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class teamTest {

    @Test
    public void testGetSetter() {
        Team team1 = new Team("Team 1");
        Setter setter = new Setter ("S1",56,56,88,99);
        team1.addPlayer(setter);
        team1.choosePlayersForTheGame();

        Setter receiveSetter = team1.getReceiveSetter();
        assertEquals("S1", receiveSetter.getName());
    }


    @Test
    public void testGetReceiver() {
        Team team1 = new Team("Team 1");
        Receiver r1 = new Receiver ("r1",56,56,88,99);
        Receiver r2 = new Receiver ("r2",56,56,88,99);
        team1.addPlayer(r1);
        team1.addPlayer(r2);
        team1.choosePlayersForTheGame();

        Receiver receiveReceiver = team1.getReceiveReceiver();


        assertTrue(receiveReceiver instanceof Receiver);
        assertTrue(((Receiver) receiveReceiver).getName().equals("r1")
                ||((Receiver) receiveReceiver).getName().equals("r2"));
    }



    @Test
    public void testGetBlocker() {
        Team team1 = new Team("Team 1");
        Blocker b1 = new Blocker ("b1",56,56,88,99);
        Blocker b2 = new Blocker ("b2",56,56,88,99);
        team1.addPlayer(b1);
        team1.addPlayer(b2);
        team1.choosePlayersForTheGame();

        Blocker serveBlocker = team1.getServeBlocker();


        assertTrue(serveBlocker instanceof Blocker);

        assertTrue(((Blocker) serveBlocker).getName().equals("b1")
                ||((Blocker) serveBlocker).getName().equals("b2"));
    }

    @Test
    public void testGetLibero() {
        Team team1 = new Team("Team 1");
        Libero  libero = new Libero ("l1",56,56,88,99);
        team1.addPlayer(libero);
        team1.choosePlayersForTheGame();

        Libero receiveLibero = team1.getReceiveLibero();
        assertEquals("l1", receiveLibero.getName());
    }

    @Test
    public void testGetAttacker() {
        Team team1 = new Team("Team 1");
        Attacker attacker = new Attacker ("a1",56,56,88,99);
        team1.addPlayer(attacker);
        team1.choosePlayersForTheGame();

        Attacker receiveAttacker = team1.getReceiveAttacker();
        assertEquals("a1", receiveAttacker.getName());
    }


    @Test
    public void testGetSerwer() {
        Team team1 = new Team("Team 1");

        Attacker attacker = new Attacker ("a1",56,56,88,99);
        Libero  libero = new Libero ("l1",56,56,88,99);
        Blocker b1 = new Blocker ("b1",56,56,88,99);
        Blocker b2 = new Blocker ("b2",56,56,88,99);
        Receiver r1 = new Receiver ("r1",56,56,88,99);
        Receiver r2 = new Receiver ("r2",56,56,88,99);
        Setter setter = new Setter ("S1",56,56,88,99);
        team1.addPlayer(setter);
        team1.addPlayer(r1);
        team1.addPlayer(r2);
        team1.addPlayer(b1);
        team1.addPlayer(b2);
        team1.addPlayer(libero);
        team1.addPlayer(attacker);

        team1.choosePlayersForTheGame();

        Player servePlayer = team1.getServePlayer();
        assertNotEquals("l1", servePlayer.getName());

    }

}

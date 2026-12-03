import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class playerTest {

    @Test
    public void testLibero() {
        Libero libero;


        libero = new Libero("L1", 69,56,77,92);
        double result = libero.play();

        assertTrue(result >= 0 && result <= 100);
        System.out.println(result);
    }

    @Test
    public void testAttacker() {
        Attacker attacker;
        attacker = new Attacker("A1", 69,56,77,92);
        double result = attacker.play();
        assertTrue(result >= 0 && result <=100);
        System.out.println(result);
    }

    @Test
    public void testReceiver() {
        Receiver receiver;
        receiver = new Receiver("R1", 69,56,77,92);
        double result = receiver.play();
        assertTrue(result >= 0 && result <= 100);
        System.out.println(result);
    }

    @Test
    public void testBlocker() {
        Blocker blocker;

        blocker = new Blocker("B1", 69,56,77,92);
        double result = blocker.play();
        assertTrue(result >= 0 && result <= 100);
        System.out.println(result);
    }

    @Test
    public void testSetter() {
        Setter setter;

        setter = new Setter("R1", 69,56,77,92);
        double result = setter.play();
        assertTrue(result >= 0 && result <= 100);
        System.out.println(result);
    }

    @Test
    public void testIncreaseAndDecreaseMorale(){
        Setter setter;

        setter = new Setter ("s1", 69,56,77,92);

        setter.increaseMorale();
        assertEquals(79, setter.getMorale());
        setter.decreaseMorale();
        assertEquals(69, setter.getMorale());
    }


    @Test
    public void testEnergy(){
        Setter setter;
        setter = new Setter("s1", 69,56,77,92);

        setter.changeEnergyAfterGame();
        assertTrue(setter.getEnergy()>=47);
        setter.rest();
        assertTrue(setter.getEnergy()<=66 && setter.getEnergy()>=0);
    }




}

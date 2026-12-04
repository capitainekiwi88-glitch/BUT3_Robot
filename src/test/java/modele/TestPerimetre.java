package modele;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class TestPerimetre {
    private Perimetre perimetre;

    @Before
    public void setUp() {
        perimetre = new Perimetre(5, 5, 5);
    }

    @Test
    public void testContientLesCoins() {
        assertTrue(perimetre.contient(0, 0, 0));
        assertTrue(perimetre.contient(5, 5, 5));
    }

    @Test
    public void testRefuseLesPositionsNegatives() {
        assertFalse(perimetre.contient(-1, 0, 0));
        assertFalse(perimetre.contient(0, -1, 0));
        assertFalse(perimetre.contient(0, 0, -1));
    }

    @Test
    public void testRefuseLesPositionsTropGrandes() {
        assertFalse(perimetre.contient(6, 0, 0));
        assertFalse(perimetre.contient(0, 6, 0));
        assertFalse(perimetre.contient(0, 0, 6));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testXMaxNegatifInterdit() {
        new Perimetre(-1, 5, 5);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testYMaxNegatifInterdit() {
        new Perimetre(5, -1, 5);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testPerimetreSansAltitudeInterdit() {
        new Perimetre(5, 5, 0);
    }
}
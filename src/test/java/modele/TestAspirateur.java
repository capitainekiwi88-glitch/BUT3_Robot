package modele;

import exceptions.DeplacementException;
import org.junit.Test;
import service.RobotManager;
import strategie.DeplacementRapide;
import strategie.DeplacementStandard;

import static enumerations.EDeplacement.A;
import static enumerations.EDeplacement.D;
import static enumerations.EDirection.EAST;
import static enumerations.EDirection.NORTH;
import static org.junit.Assert.*;

public class TestAspirateur {
    @Test
    public void testAspirateurUtiliseSaStrategieDeplacement() throws DeplacementException {
        Aspirateur aspirateur = new Aspirateur(5, 5, 1, 2, NORTH);

        assertTrue(aspirateur.getStrategieDeplacement() instanceof DeplacementStandard);
        assertNotSame(aspirateur.getStrategieDeplacement(),
                new Aspirateur(5, 5, 1, 2, NORTH).getStrategieDeplacement());

        RobotManager manager = new RobotManager(aspirateur);
        manager.deplacement(A);
        assertPosition(aspirateur, 1, 1, NORTH);
        manager.deplacement(D);
        manager.deplacement(A);
        assertPosition(aspirateur, 2, 1, EAST);
    }

    @Test
    public void testAspirateurParDefautConserveSaPositionInitiale() {
        Aspirateur aspirateur = new Aspirateur();

        assertPosition(aspirateur, 1, 2, NORTH);
        assertNotNull(aspirateur.getGrille());
        assertNotNull(aspirateur.getStrategieDeplacement());
    }

    @Test
    public void testStrategiePersonnaliseeInjectee() throws DeplacementException {
        DeplacementRapide strategie = new DeplacementRapide();
        Aspirateur aspirateur = new Aspirateur(5, 5, 1, 2, EAST, strategie);

        assertSame(strategie, aspirateur.getStrategieDeplacement());
        new RobotManager(aspirateur).deplacement(A);
        assertPosition(aspirateur, 3, 2, EAST);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testStrategieNullInterdite() {
        new Aspirateur(5, 5, 1, 2, NORTH, null);
    }

    private static void assertPosition(Aspirateur aspirateur, int x, int y,
                                       enumerations.EDirection direction) {
        assertEquals(x, aspirateur.getCaseFinale().getX());
        assertEquals(y, aspirateur.getCaseFinale().getY());
        assertEquals(direction, aspirateur.getSens());
    }
}

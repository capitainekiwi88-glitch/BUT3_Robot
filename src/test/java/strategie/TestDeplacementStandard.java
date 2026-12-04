package strategie;

import enumerations.EDirection;
import exceptions.DeplacementException;
import modele.Tondeuse;
import org.junit.Before;
import org.junit.Test;

import static enumerations.EDeplacement.*;
import static enumerations.EDirection.*;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

public class TestDeplacementStandard {
    private StrategieDeplacement strategie;

    @Before
    public void setUp() {
        strategie = new DeplacementStandard();
    }

    @Test
    public void testAvancerDansChaqueDirection() throws DeplacementException {
        verifierAvance(NORTH, 2, 1);
        verifierAvance(SOUTH, 2, 3);
        verifierAvance(EAST, 3, 2);
        verifierAvance(WEST, 1, 2);
    }

    @Test
    public void testQuatreRotationsADroite() throws DeplacementException {
        Tondeuse robot = new Tondeuse(5, 5, 2, 2, NORTH);
        for (EDirection attendue : new EDirection[]{EAST, SOUTH, WEST, NORTH}) {
            strategie.deplacer(robot, D);
            assertPosition(robot, 2, 2, attendue);
        }
    }

    @Test
    public void testQuatreRotationsAGauche() throws DeplacementException {
        Tondeuse robot = new Tondeuse(5, 5, 2, 2, NORTH);
        for (EDirection attendue : new EDirection[]{WEST, SOUTH, EAST, NORTH}) {
            strategie.deplacer(robot, G);
            assertPosition(robot, 2, 2, attendue);
        }
    }

    @Test
    public void testSortieInterditeSurChaqueBord() {
        verifierSortie(2, 0, NORTH);
        verifierSortie(2, 5, SOUTH);
        verifierSortie(5, 2, EAST);
        verifierSortie(0, 2, WEST);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testRobotNullInterdit() throws DeplacementException {
        strategie.deplacer(null, A);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCommandeNullInterdite() throws DeplacementException {
        strategie.deplacer(new Tondeuse(5, 5, 2, 2, NORTH), null);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testAvancerSansOrientationInterdit() throws DeplacementException {
        strategie.deplacer(new Tondeuse(5, 5, 2, 2, null), A);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testTournerSansOrientationInterdit() throws DeplacementException {
        strategie.deplacer(new Tondeuse(5, 5, 2, 2, null), D);
    }

    private void verifierAvance(EDirection sens, int x, int y) throws DeplacementException {
        Tondeuse robot = new Tondeuse(5, 5, 2, 2, sens);
        strategie.deplacer(robot, A);
        assertPosition(robot, x, y, sens);
    }

    private void verifierSortie(int x, int y, EDirection sens) {
        Tondeuse robot = new Tondeuse(5, 5, x, y, sens);
        try {
            strategie.deplacer(robot, A);
            fail("Une exception était attendue vers " + sens);
        } catch (DeplacementException attendue) {
            assertPosition(robot, x, y, sens);
        }
    }

    private static void assertPosition(Tondeuse robot, int x, int y, EDirection sens) {
        assertEquals(x, robot.getCaseFinale().getX());
        assertEquals(y, robot.getCaseFinale().getY());
        assertEquals(sens, robot.getSens());
    }
}

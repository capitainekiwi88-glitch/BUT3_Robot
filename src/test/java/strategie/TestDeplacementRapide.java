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

public class TestDeplacementRapide {
    private StrategieDeplacement strategie;

    @Before
    public void setUp() {
        strategie = new DeplacementRapide();
    }

    @Test
    public void testAvancerDeDeuxCasesDansChaqueDirection() throws DeplacementException {
        verifierAvance(NORTH, 2, 0);
        verifierAvance(SOUTH, 2, 4);
        verifierAvance(EAST, 4, 2);
        verifierAvance(WEST, 0, 2);
    }

    @Test
    public void testRotationSansChangerDePosition() throws DeplacementException {
        Tondeuse robot = new Tondeuse(5, 5, 2, 2, NORTH);
        strategie.deplacer(robot, D);
        assertPosition(robot, 2, 2, EAST);
        strategie.deplacer(robot, G);
        assertPosition(robot, 2, 2, NORTH);
    }

    @Test
    public void testArriveeSurLeBordAutorisee() throws DeplacementException {
        Tondeuse robot = new Tondeuse(5, 5, 3, 2, EAST);
        strategie.deplacer(robot, A);
        assertPosition(robot, 5, 2, EAST);
    }

    @Test
    public void testDepassementDUneCaseInterdit() {
        Tondeuse robot = new Tondeuse(5, 5, 2, 1, NORTH);
        try {
            strategie.deplacer(robot, A);
            fail("Une exception était attendue");
        } catch (DeplacementException attendue) {
            assertPosition(robot, 2, 1, NORTH);
        }
    }

    private void verifierAvance(EDirection sens, int x, int y) throws DeplacementException {
        Tondeuse robot = new Tondeuse(5, 5, 2, 2, sens);
        strategie.deplacer(robot, A);
        assertPosition(robot, x, y, sens);
    }

    private static void assertPosition(Tondeuse robot, int x, int y, EDirection sens) {
        assertEquals(x, robot.getCaseFinale().getX());
        assertEquals(y, robot.getCaseFinale().getY());
        assertEquals(sens, robot.getSens());
    }
}

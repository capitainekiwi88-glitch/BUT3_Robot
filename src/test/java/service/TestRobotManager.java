package service;

import enumerations.EDeplacement;
import exceptions.DeplacementException;
import interfaces.IRobot;
import modele.Aspirateur;
import org.junit.Test;
import strategie.StrategieDeplacement;

import static enumerations.EDirection.NORTH;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;

public class TestRobotManager {

    /** Fausse stratégie : retient ce que le manager lui transmet. */
    private static class StrategieEspion implements StrategieDeplacement {
        private IRobot robotRecu;
        private EDeplacement commandeRecue;

        @Override
        public void deplacer(IRobot robot, EDeplacement commande) {
            robotRecu = robot;
            commandeRecue = commande;
        }
    }

    @Test
    public void testManagerDelegueALaStrategieDuRobot() throws DeplacementException {
        StrategieEspion espion = new StrategieEspion();
        Aspirateur robot = new Aspirateur(5, 5, 1, 2, NORTH, espion);

        new RobotManager(robot).deplacement(EDeplacement.A);

        assertSame(robot, espion.robotRecu);
        assertEquals(EDeplacement.A, espion.commandeRecue);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testManagerSansRobotInterdit() {
        new RobotManager(null);
    }
}

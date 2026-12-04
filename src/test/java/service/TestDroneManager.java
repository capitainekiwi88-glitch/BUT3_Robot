package service;

import enumerations.ECommandeDrone;
import enumerations.EDirection;
import exceptions.DeplacementException;
import interfaces.IDrone;
import modele.Drone;
import modele.Perimetre;
import org.junit.Test;
import strategie.StrategieDeplacementDrone;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;

public class TestDroneManager {

    /** Fausse stratégie : retient ce que le manager lui transmet. */
    private static class StrategieEspion implements StrategieDeplacementDrone {
        private IDrone droneRecu;
        private ECommandeDrone commandeRecue;

        @Override
        public void deplacer(IDrone drone, ECommandeDrone commande) {
            droneRecu = drone;
            commandeRecue = commande;
        }
    }

    @Test
    public void testManagerDelegueALaStrategieDuDrone() throws DeplacementException {
        StrategieEspion espion = new StrategieEspion();
        Drone drone = new Drone(new Perimetre(5, 5, 5), 0, 0, EDirection.NORTH, espion);

        new DroneManager(drone).deplacement(ECommandeDrone.DECOLLER);

        assertSame(drone, espion.droneRecu);
        assertEquals(ECommandeDrone.DECOLLER, espion.commandeRecue);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testManagerSansDroneInterdit() {
        new DroneManager(null);
    }
}

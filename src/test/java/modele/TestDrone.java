package modele;

import enumerations.ECommandeDrone;
import enumerations.EDirection;
import enumerations.EEtatDrone;
import exceptions.DeplacementException;
import org.junit.Before;
import org.junit.Test;
import service.DroneManager;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

public class TestDrone {
    private Perimetre perimetre;
    private Drone drone;
    private DroneManager manager;

    @Before
    public void setUp() {
        perimetre = new Perimetre(5, 5, 5);
        drone = new Drone(perimetre, 1, 2, EDirection.NORTH);
        manager = new DroneManager(drone);
    }

    @Test
    public void testDroneDemarreAuSol() {
        assertPosition(1, 2, 0);
        assertEquals(EDirection.NORTH, drone.getSens());
        assertEquals(EEtatDrone.AU_SOL, drone.getEtat());
    }

    @Test
    public void testMiseAJourPositionOrientationEtEtat() {
        drone.setPosition(3, 4, 2);
        drone.setSens(EDirection.NORTH_WEST);
        drone.setEtat(EEtatDrone.EN_VOL);

        assertPosition(3, 4, 2);
        assertEquals(EDirection.NORTH_WEST, drone.getSens());
        assertEquals(EEtatDrone.EN_VOL, drone.getEtat());
        assertEquals("Drone : X = 3, Y = 4, Z = 2, orientation : NORTH_WEST, état : EN_VOL",
                drone.toString());
    }

    @Test
    public void testDecollage() throws DeplacementException {
        manager.deplacement(ECommandeDrone.DECOLLER);
        assertPosition(1, 2, 1);
        assertEquals(EEtatDrone.EN_VOL, drone.getEtat());
    }

    @Test
    public void testAtterrissage() throws DeplacementException {
        manager.deplacement(ECommandeDrone.DECOLLER);
        manager.deplacement(ECommandeDrone.ATTERRIR);
        assertPosition(1, 2, 0);
        assertEquals(EEtatDrone.AU_SOL, drone.getEtat());
    }

    @Test
    public void testDecollerEnVolInterdit() throws DeplacementException {
        manager.deplacement(ECommandeDrone.DECOLLER);
        try {
            manager.deplacement(ECommandeDrone.DECOLLER);
            fail("Une exception était attendue");
        } catch (DeplacementException attendue) {
            assertPosition(1, 2, 1);
            assertEquals(EEtatDrone.EN_VOL, drone.getEtat());
        }
    }

    @Test
    public void testAtterrirAuSolInterdit() {
        try {
            manager.deplacement(ECommandeDrone.ATTERRIR);
            fail("Une exception était attendue");
        } catch (DeplacementException attendue) {
            assertPosition(1, 2, 0);
            assertEquals(EEtatDrone.AU_SOL, drone.getEtat());
        }
    }

    @Test(expected = IllegalArgumentException.class)
    public void testDepartHorsPerimetreInterdit() {
        new Drone(perimetre, 6, 0, EDirection.NORTH);
    }

    @Test
    public void testPositionHorsPerimetreRefusee() {
        try {
            drone.setPosition(0, 0, 6);
            fail("Une exception était attendue");
        } catch (IllegalArgumentException attendue) {
            assertPosition(1, 2, 0);
        }
    }

    @Test(expected = IllegalArgumentException.class)
    public void testPerimetreObligatoire() {
        new Drone(null, 0, 0, EDirection.NORTH);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testOrientationObligatoire() {
        new Drone(perimetre, 0, 0, null);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testNouvelleOrientationObligatoire() {
        drone.setSens(null);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testStrategieObligatoire() {
        new Drone(perimetre, 0, 0, EDirection.NORTH, null);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testManagerSansDroneInterdit() {
        new DroneManager(null);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCommandeNulleInterdite() throws DeplacementException {
        manager.deplacement(null);
    }

    private void assertPosition(int x, int y, int z) {
        assertEquals(x, drone.getX());
        assertEquals(y, drone.getY());
        assertEquals(z, drone.getZ());
    }
}
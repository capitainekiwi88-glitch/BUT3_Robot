package modele;

import enumerations.ECommandeDrone;
import enumerations.EDirection;
import exceptions.DeplacementException;
import org.junit.Before;
import org.junit.Test;
import service.DroneManager;

import static org.junit.Assert.assertEquals;

public class TestDronePositionDepart {
    private Perimetre perimetre;
    private Drone drone;

    @Before
    public void setUp() {
        perimetre = new Perimetre(5, 5, 5);
        drone = new Drone(perimetre, 1, 2, EDirection.NORTH);
    }

    @Test
    public void testPositionDepartMemorisee() {
        assertDepart(drone, 1, 2);
    }

    @Test
    public void testPositionDepartInchangeeApresDeplacement() {
        drone.setPosition(4, 5, 3);
        assertDepart(drone, 1, 2);
    }

    @Test
    public void testPositionDepartInchangeeApresUnVol() throws DeplacementException {
        DroneManager manager = new DroneManager(drone);
        manager.deplacement(ECommandeDrone.DECOLLER);
        drone.setPosition(3, 3, 2);
        manager.deplacement(ECommandeDrone.ATTERRIR);
        assertDepart(drone, 1, 2);
    }

    @Test
    public void testChaqueDroneASaPositionDepart() {
        Drone autre = new Drone(perimetre, 5, 0, EDirection.EAST);
        assertDepart(drone, 1, 2);
        assertDepart(autre, 5, 0);
    }

    private static void assertDepart(Drone drone, int x, int y) {
        assertEquals(x, drone.getXDepart());
        assertEquals(y, drone.getYDepart());
    }
}

package strategie;

import enumerations.EDirection;
import enumerations.EEtatDrone;
import exceptions.DeplacementException;
import modele.Drone;
import modele.Perimetre;
import org.junit.Before;
import org.junit.Test;

import static enumerations.ECommandeDrone.*;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

public class TestDeplacementDrone {
    private StrategieDeplacementDrone strategie;
    private Drone drone;

    @Before
    public void setUp() {
        strategie = new DeplacementDrone();
        drone = new Drone(new Perimetre(5, 5, 5), 2, 3, EDirection.EAST);
    }

    @Test
    public void testDecollerMonteAUnMetre() throws DeplacementException {
        strategie.deplacer(drone, DECOLLER);
        assertDrone(2, 3, 1, EEtatDrone.EN_VOL);
    }

    @Test
    public void testAtterrirDepuisUneHauteAltitude() throws DeplacementException {
        strategie.deplacer(drone, DECOLLER);
        drone.setPosition(4, 1, 5);
        strategie.deplacer(drone, ATTERRIR);
        assertDrone(4, 1, 0, EEtatDrone.AU_SOL);
    }

    @Test
    public void testRedecollerApresAtterrissage() throws DeplacementException {
        strategie.deplacer(drone, DECOLLER);
        strategie.deplacer(drone, ATTERRIR);
        strategie.deplacer(drone, DECOLLER);
        assertDrone(2, 3, 1, EEtatDrone.EN_VOL);
    }

    @Test
    public void testDoubleDecollageExpliqueLErreur() throws DeplacementException {
        strategie.deplacer(drone, DECOLLER);
        try {
            strategie.deplacer(drone, DECOLLER);
            fail("Une exception était attendue");
        } catch (DeplacementException attendue) {
            assertEquals("Décollage impossible : le drone est déjà en vol", attendue.getMessage());
        }
    }

    @Test
    public void testAtterrirAuSolExpliqueLErreur() {
        try {
            strategie.deplacer(drone, ATTERRIR);
            fail("Une exception était attendue");
        } catch (DeplacementException attendue) {
            assertEquals("Atterrissage impossible : le drone est déjà au sol", attendue.getMessage());
        }
    }

    @Test(expected = IllegalArgumentException.class)
    public void testDroneNullInterdit() throws DeplacementException {
        strategie.deplacer(null, DECOLLER);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCommandeNullInterdite() throws DeplacementException {
        strategie.deplacer(drone, null);
    }

    private void assertDrone(int x, int y, int z, EEtatDrone etat) {
        assertEquals(x, drone.getX());
        assertEquals(y, drone.getY());
        assertEquals(z, drone.getZ());
        assertEquals(etat, drone.getEtat());
    }
}

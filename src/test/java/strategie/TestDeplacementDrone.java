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
    private Perimetre perimetre;

    @Before
    public void setUp() {
        strategie = new DeplacementDrone();
        perimetre = new Perimetre(5, 5, 5);
        drone = new Drone(perimetre, 2, 3, EDirection.EAST);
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
    public void testAvancerEtReculerDansLesHuitDirections() throws DeplacementException {
        for (EDirection sens : EDirection.values()) {
            Drone droneDirection = new Drone(perimetre, 2, 2, sens);
            strategie.deplacer(droneDirection, DECOLLER);

            strategie.deplacer(droneDirection, AVANCER);
            assertEquals(2 + sens.getDx(), droneDirection.getX());
            assertEquals(2 + sens.getDy(), droneDirection.getY());
            assertEquals(1, droneDirection.getZ());

            strategie.deplacer(droneDirection, RECULER);
            assertEquals(2, droneDirection.getX());
            assertEquals(2, droneDirection.getY());
        }
    }

    @Test
    public void testRotationsParcourentToutesLesOrientations() throws DeplacementException {
        drone.setSens(EDirection.NORTH);
        strategie.deplacer(drone, DECOLLER);

        EDirection[] rotationsDroite = {
                EDirection.NORTH_EAST, EDirection.EAST, EDirection.SOUTH_EAST,
                EDirection.SOUTH, EDirection.SOUTH_WEST, EDirection.WEST,
                EDirection.NORTH_WEST, EDirection.NORTH
        };
        for (EDirection attendue : rotationsDroite) {
            strategie.deplacer(drone, TOURNER_DROITE);
            assertEquals(attendue, drone.getSens());
        }

        EDirection[] rotationsGauche = {
                EDirection.NORTH_WEST, EDirection.WEST, EDirection.SOUTH_WEST,
                EDirection.SOUTH, EDirection.SOUTH_EAST, EDirection.EAST,
                EDirection.NORTH_EAST, EDirection.NORTH
        };
        for (EDirection attendue : rotationsGauche) {
            strategie.deplacer(drone, TOURNER_GAUCHE);
            assertEquals(attendue, drone.getSens());
        }
    }

    @Test
    public void testMonterEtDescendreRespectentLesLimitesDAltitude() throws DeplacementException {
        Drone droneAltitude = new Drone(new Perimetre(5, 5, 2), 2, 3, EDirection.EAST);
        strategie.deplacer(droneAltitude, DECOLLER);
        strategie.deplacer(droneAltitude, MONTER);
        assertDrone(droneAltitude, 2, 3, 2);

        assertCommandeRefuseeSansDeplacement(droneAltitude, MONTER);
        assertDrone(droneAltitude, 2, 3, 2);

        strategie.deplacer(droneAltitude, DESCENDRE);
        assertDrone(droneAltitude, 2, 3, 1);
        assertCommandeRefuseeSansDeplacement(droneAltitude, DESCENDRE);
        assertDrone(droneAltitude, 2, 3, 1);
    }

    @Test
    public void testDeplacementHorizontalHorsPerimetreRefuse() throws DeplacementException {
        for (EDirection sens : EDirection.values()) {
            int x = sens.getDx() > 0 ? 5 : sens.getDx() < 0 ? 0 : 2;
            int y = sens.getDy() > 0 ? 5 : sens.getDy() < 0 ? 0 : 2;
            Drone droneLimite = new Drone(perimetre, x, y, sens);
            strategie.deplacer(droneLimite, DECOLLER);

            assertCommandeRefuseeSansDeplacement(droneLimite, AVANCER);
            assertDrone(droneLimite, x, y, 1);

            int xDepartRecul = sens.getDx() > 0 ? 0 : sens.getDx() < 0 ? 5 : 2;
            int yDepartRecul = sens.getDy() > 0 ? 0 : sens.getDy() < 0 ? 5 : 2;
            Drone droneEnLimite = new Drone(perimetre, xDepartRecul, yDepartRecul, sens);
            strategie.deplacer(droneEnLimite, DECOLLER);
            assertCommandeRefuseeSansDeplacement(droneEnLimite, RECULER);
            assertDrone(droneEnLimite, xDepartRecul, yDepartRecul, 1, EEtatDrone.EN_VOL);
        }
    }

    @Test
    public void testCommandesDeVolSontRefuseesAuSol() {
        for (enumerations.ECommandeDrone commande : new enumerations.ECommandeDrone[]{
                AVANCER, RECULER, MONTER, DESCENDRE, TOURNER_GAUCHE,
                TOURNER_DROITE, STATIONNAIRE
        }) {
            try {
                strategie.deplacer(drone, commande);
                fail("La commande " + commande + " devrait être refusée au sol");
            } catch (DeplacementException attendue) {
                assertDrone(2, 3, 0, EEtatDrone.AU_SOL);
            }
        }
    }

    @Test
    public void testStationnaireConserveLaPositionEtLOrientation() throws DeplacementException {
        strategie.deplacer(drone, DECOLLER);
        strategie.deplacer(drone, MONTER);
        strategie.deplacer(drone, STATIONNAIRE);

        assertDrone(2, 3, 2, EEtatDrone.EN_VOL);
        assertEquals(EDirection.EAST, drone.getSens());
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

    private static void assertDrone(Drone drone, int x, int y, int z, EEtatDrone etat) {
        assertEquals(x, drone.getX());
        assertEquals(y, drone.getY());
        assertEquals(z, drone.getZ());
        assertEquals(etat, drone.getEtat());
    }

    private static void assertDrone(Drone drone, int x, int y, int z) {
        assertDrone(drone, x, y, z, EEtatDrone.EN_VOL);
    }

    private void assertCommandeRefuseeSansDeplacement(Drone drone, enumerations.ECommandeDrone commande) {
        int x = drone.getX();
        int y = drone.getY();
        int z = drone.getZ();
        try {
            strategie.deplacer(drone, commande);
            fail("La commande " + commande + " devrait être refusée");
        } catch (DeplacementException attendue) {
            assertEquals(x, drone.getX());
            assertEquals(y, drone.getY());
            assertEquals(z, drone.getZ());
        }
    }
}

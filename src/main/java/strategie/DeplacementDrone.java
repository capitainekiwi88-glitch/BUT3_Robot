package strategie;

import enumerations.ECommandeDrone;
import enumerations.EDirection;
import enumerations.EEtatDrone;
import exceptions.DeplacementException;
import interfaces.IDrone;

public class DeplacementDrone implements StrategieDeplacementDrone {

    private static final int ALTITUDE_SOL = 0;
    private static final int ALTITUDE_DECOLLAGE = 1;

    @Override
    public void deplacer(IDrone drone, ECommandeDrone commande)
            throws DeplacementException {

        if (drone == null || commande == null) {
            throw new IllegalArgumentException(
                    "Le drone et la commande sont obligatoires");
        }

        switch (commande) {
            case DECOLLER:
                decoller(drone);
                break;
            case ATTERRIR:
                atterrir(drone);
                break;
            case AVANCER:
                avancer(drone);
                break;
            case RECULER:
                reculer(drone);
                break;
            case MONTER:
                monter(drone);
                break;
            case DESCENDRE:
                descendre(drone);
                break;
            case TOURNER_GAUCHE:
                tourner(drone, false);
                break;
            case TOURNER_DROITE:
                tourner(drone, true);
                break;
            case STATIONNAIRE:
                stationnaire(drone);
                break;
            default:
                throw new IllegalArgumentException(
                        "Commande inconnue : " + commande);
        }
    }

    private void decoller(IDrone drone)
            throws DeplacementException {

        if (drone.getEtat() != EEtatDrone.AU_SOL) {
            throw new DeplacementException(
                    "Décollage impossible : le drone est déjà en vol");
        }

        deplacerVers(drone, drone.getX(), drone.getY(),
                ALTITUDE_DECOLLAGE);

        drone.setEtat(EEtatDrone.EN_VOL);
    }

    private void atterrir(IDrone drone)
            throws DeplacementException {

        if (drone.getEtat() != EEtatDrone.EN_VOL) {
            throw new DeplacementException(
                    "Atterrissage impossible : le drone est déjà au sol"
            );
        }

        deplacerVers(
                drone,
                drone.getX(),
                drone.getY(),
                ALTITUDE_SOL
        );

        drone.setEtat(EEtatDrone.AU_SOL);
    }

    private void verifierEnVol(IDrone drone)
            throws DeplacementException {

        if (drone.getEtat() != EEtatDrone.EN_VOL) {
            throw new DeplacementException(
                    "Le drone doit être en vol");
        }
    }

    private void deplacerVers(IDrone drone, int x, int y, int z)
            throws DeplacementException {

        if (!drone.getPerimetre().contient(x, y, z)) {
            throw new DeplacementException(
                    "Déplacement hors du périmètre : ("
                            + x + ", " + y + ", " + z + ")");
        }

        drone.setPosition(x, y, z);
    }

    private void avancer(IDrone drone)
            throws DeplacementException {

        verifierEnVol(drone);

        EDirection sens = drone.getSens();

        deplacerVers(
                drone,
                drone.getX() + sens.getDx(),
                drone.getY() + sens.getDy(),
                drone.getZ()
        );
    }

    private void reculer(IDrone drone)
            throws DeplacementException {

        verifierEnVol(drone);

        EDirection sens = drone.getSens();

        deplacerVers(
                drone,
                drone.getX() - sens.getDx(),
                drone.getY() - sens.getDy(),
                drone.getZ()
        );
    }

    private void monter(IDrone drone)
            throws DeplacementException {

        verifierEnVol(drone);

        deplacerVers(
                drone,
                drone.getX(),
                drone.getY(),
                drone.getZ() + 1
        );
    }

    private void descendre(IDrone drone)
            throws DeplacementException {

        verifierEnVol(drone);

        if (drone.getZ() <= ALTITUDE_DECOLLAGE) {
            throw new DeplacementException(
                    "Altitude minimale atteinte. Utilisez ATTERRIR");
        }

        deplacerVers(
                drone,
                drone.getX(),
                drone.getY(),
                drone.getZ() - 1
        );
    }

    private void tourner(IDrone drone, boolean droite)
            throws DeplacementException {

        verifierEnVol(drone);

        if (droite) {
            drone.setSens(drone.getSens().tournerDroite());
        } else {
            drone.setSens(drone.getSens().tournerGauche());
        }
    }

    private void stationnaire(IDrone drone)
            throws DeplacementException {

        verifierEnVol(drone);

        // Le drone conserve sa position,
        // son altitude et son orientation.
    }
}
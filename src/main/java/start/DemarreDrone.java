package start;

import enumerations.ECommandeDrone;
import enumerations.EDirection;
import exceptions.DeplacementException;
import modele.Drone;
import modele.Perimetre;
import service.DroneManager;

public class DemarreDrone {

    public static void main(String[] args)
            throws DeplacementException {

        Perimetre perimetre = new Perimetre(5, 5, 5);

        Drone drone = new Drone(
                perimetre, 2, 2, EDirection.NORTH
        );

        DroneManager manager = new DroneManager(drone);

        System.out.println("Initialisation : " + drone);

        manager.deplacement(ECommandeDrone.DECOLLER);
        System.out.println("Décollage : " + drone);

        manager.deplacement(ECommandeDrone.AVANCER);
        System.out.println("Avancer : " + drone);

        manager.deplacement(ECommandeDrone.TOURNER_DROITE);
        System.out.println("Rotation droite : " + drone);

        manager.deplacement(ECommandeDrone.AVANCER);
        System.out.println("Déplacement diagonal : " + drone);

        manager.deplacement(ECommandeDrone.MONTER);
        System.out.println("Monter : " + drone);

        manager.deplacement(ECommandeDrone.DESCENDRE);
        System.out.println("Descendre : " + drone);

        manager.deplacement(ECommandeDrone.RECULER);
        System.out.println("Reculer : " + drone);

        manager.deplacement(ECommandeDrone.TOURNER_GAUCHE);
        System.out.println("Rotation gauche : " + drone);

        manager.deplacement(ECommandeDrone.STATIONNAIRE);
        System.out.println("Stationnaire : " + drone);

        manager.deplacement(ECommandeDrone.ATTERRIR);
        System.out.println("Atterrissage : " + drone);
    }
}
package service;

import enumerations.ECommandeDrone;
import exceptions.DeplacementException;
import interfaces.IDrone;

/** Contexte du pattern Strategy : délègue la commande à la stratégie du drone. */
public class DroneManager {
    private final IDrone drone;

    public DroneManager(IDrone drone) {
        if (drone == null) {
            throw new IllegalArgumentException("Un drone est obligatoire");
        }
        this.drone = drone;
    }

    public void deplacement(ECommandeDrone commande) throws DeplacementException {
        drone.getStrategieDeplacement().deplacer(drone, commande);
    }
}

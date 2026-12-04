package strategie;

import enumerations.ECommandeDrone;
import exceptions.DeplacementException;
import interfaces.IDrone;

/** Contrat Strategy du drone : exécute une commande sur le drone. */
public interface StrategieDeplacementDrone {
    void deplacer(IDrone drone, ECommandeDrone commande) throws DeplacementException;
}

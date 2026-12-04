package interfaces;

import enumerations.EDirection;
import enumerations.EEtatDrone;
import modele.Perimetre;
import strategie.StrategieDeplacementDrone;

/** Interface permettant de piloter le drone sans connaître son type concret. */
public interface IDrone {
    int getX();
    int getY();
    int getZ();
    /** Point de départ du drone, au sol. */
    int getXDepart();
    int getYDepart();
    void setPosition(int x, int y, int z);
    EDirection getSens();
    EEtatDrone getEtat();
    void setEtat(EEtatDrone etat);
    Perimetre getPerimetre();
    StrategieDeplacementDrone getStrategieDeplacement();

    void setSens(EDirection sens);
}

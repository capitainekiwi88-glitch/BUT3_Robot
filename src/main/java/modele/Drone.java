package modele;

import enumerations.EDirection;
import enumerations.EEtatDrone;
import interfaces.IDrone;
import strategie.DeplacementDrone;
import strategie.StrategieDeplacementDrone;

/** Robot volant : sa stratégie détermine son comportement de déplacement. */
public class Drone implements IDrone {
    private final Perimetre perimetre;
    private final StrategieDeplacementDrone strategieDeplacement;
    private EDirection sens;
    private final int xDepart;
    private final int yDepart;
    private int x;
    private int y;
    private int z;
    private EEtatDrone etat;

    /** Drone avec le comportement de base. */
    public Drone(Perimetre perimetre, int x, int y, EDirection sens) {
        this(perimetre, x, y, sens, new DeplacementDrone());
    }

    /** Le drone démarre toujours au sol (z = 0). */
    public Drone(Perimetre perimetre, int x, int y, EDirection sens,
                 StrategieDeplacementDrone strategieDeplacement) {
        if (perimetre == null || sens == null || strategieDeplacement == null) {
            throw new IllegalArgumentException("Périmètre, orientation et stratégie obligatoires");
        }
        this.perimetre = perimetre;
        this.sens = sens;
        this.strategieDeplacement = strategieDeplacement;
        setPosition(x, y, 0);
        this.xDepart = x;
        this.yDepart = y;
        this.etat = EEtatDrone.AU_SOL;
    }

    /** Refuse toute position hors du périmètre. */
    @Override
    public void setPosition(int x, int y, int z) {
        if (!perimetre.contient(x, y, z)) {
            throw new IllegalArgumentException(
                    "Position hors du périmètre : (" + x + ", " + y + ", " + z + ")");
        }
        this.x = x;
        this.y = y;
        this.z = z;
    }

    @Override public int getX() { return x; }
    @Override public int getY() { return y; }
    @Override public int getZ() { return z; }
    @Override public int getXDepart() { return xDepart; }
    @Override public int getYDepart() { return yDepart; }
    @Override public EDirection getSens() { return sens; }
    @Override public EEtatDrone getEtat() { return etat; }
    @Override public void setEtat(EEtatDrone etat) { this.etat = etat; }
    @Override public Perimetre getPerimetre() { return perimetre; }
    @Override public StrategieDeplacementDrone getStrategieDeplacement() { return strategieDeplacement; }

    @Override
    public String toString() {
        return "Drone : X = " + x + ", Y = " + y + ", Z = " + z
                + ", orientation : " + sens + ", état : " + etat;
    }

    @Override
    public void setSens(EDirection sens) {
        if (sens == null) {
            throw new IllegalArgumentException(
                    "Orientation obligatoire"
            );
        }

        this.sens = sens;
    }
}

package modele;

/** Zone autorisée du drone : de 0 jusqu'au maximum sur chaque axe. */
public class Perimetre {
    private final int xMax;
    private final int yMax;
    private final int zMax;

    public Perimetre(int xMax, int yMax, int zMax) {
        if (xMax < 0 || yMax < 0 || zMax < 1) {
            throw new IllegalArgumentException("Périmètre invalide");
        }
        this.xMax = xMax;
        this.yMax = yMax;
        this.zMax = zMax;
    }

    public boolean contient(int x, int y, int z) {
        return x >= 0 && x <= xMax
                && y >= 0 && y <= yMax
                && z >= 0 && z <= zMax;
    }
}
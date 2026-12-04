package modele;

import enumerations.EDirection;
import interfaces.IRobot;
import strategie.DeplacementStandard;
import strategie.StrategieDeplacement;


/** Robot aspirateur utilisant son propre contexte de déplacement. */

public class Aspirateur implements IRobot {
    private final Grille grille;
    private Case caseFinale;
    private EDirection sens;
    private final StrategieDeplacement strategieDeplacement;

    public Aspirateur() {
        this(5, 5, 1, 2, EDirection.NORTH);
    }

    public Aspirateur(int lignes, int colonnes, int posX, int posY, EDirection sens) {
        this(lignes, colonnes, posX, posY, sens, new DeplacementStandard());
    }

    public Aspirateur(int lignes, int colonnes, int posX, int posY, EDirection sens,
                      StrategieDeplacement strategieDeplacement) {
        if (strategieDeplacement == null) {
            throw new IllegalArgumentException("La stratégie de déplacement ne peut pas être null");
        }
        this.grille = new Grille(lignes, colonnes);
        this.caseFinale = grille.getCase(posX, posY);
        this.sens = sens;
        this.strategieDeplacement = strategieDeplacement;
    }

    @Override
    public EDirection getSens() {
        return sens;
    }

    @Override
    public void setSens(EDirection sens) {
        this.sens = sens;
    }

    @Override
    public Case getCaseFinale() {
        return caseFinale;
    }

    @Override
    public void setCaseFinale(Case caseFinale) {
        this.caseFinale = caseFinale;
    }

    @Override
    public Grille getGrille() {
        return grille;
    }

    @Override
    public StrategieDeplacement getStrategieDeplacement() {
        return strategieDeplacement;
    }
}

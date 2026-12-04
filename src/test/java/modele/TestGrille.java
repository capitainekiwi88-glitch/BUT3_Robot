package modele;

import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

public class TestGrille {

    private Grille grille;

    @Before
    public void setUp() {
        // Grille (5,5) : bornes incluses, donc 6 * 6 = 36 cases
        this.grille = new Grille(5,5);
    }

    @Test
    public void testVerifierNombreCases() {
        Assert.assertEquals(36, grille.getTaille());
    }

    @Test
    public void testChaqueCaseALesBonnesCoordonnees() {
        for (int x = 0; x <= 5; x++) {
            for (int y = 0; y <= 5; y++) {
                assertCase(grille.getCase(x, y), x, y);
            }
        }
    }

    @Test
    public void testGrilleRectangulaire() {
        Grille rectangle = new Grille(3, 5);
        Assert.assertEquals(24, rectangle.getTaille());
        assertCase(rectangle.getCase(3, 5), 3, 5);
    }

    @Test(expected = IndexOutOfBoundsException.class)
    public void testXNegatifRefuse() {
        grille.getCase(-1, 0);
    }

    @Test(expected = IndexOutOfBoundsException.class)
    public void testYNegatifRefuse() {
        grille.getCase(0, -1);
    }

    @Test(expected = IndexOutOfBoundsException.class)
    public void testXTropGrandRefuse() {
        grille.getCase(6, 0);
    }

    @Test(expected = IndexOutOfBoundsException.class)
    public void testYTropGrandRefuse() {
        grille.getCase(0, 6);
    }

    private static void assertCase(Case element, int x, int y) {
        Assert.assertEquals(x, element.getX());
        Assert.assertEquals(y, element.getY());
    }
}

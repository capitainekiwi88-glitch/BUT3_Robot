package dao;

import org.junit.Test;

import java.io.FileNotFoundException;

import static org.junit.Assert.assertEquals;

public class TestFileReader {

    @Test
    public void testLectureDuFichierTondeuse() throws FileNotFoundException {
        String contenu = new FileReader().read();
        assertEquals("5 5 1 2 N GAGAGAGAA 3 3 E AADAADADDA", contenu.trim());
    }
}

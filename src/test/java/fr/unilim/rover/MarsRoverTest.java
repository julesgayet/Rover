package fr.unilim.rover;

import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

public class MarsRoverTest {

    @Test
    public void testExempleDeLaSpec() {
        Grille grille = new Grille(100);
        grille.definirObstacles(Arrays.asList(new Position(10, 10)));
        MarsRover rover = new MarsRover(0, 0, Direction.NORD, grille);

        String resultat = rover.executerCommandes("ffrff");
        assertEquals("2:2:EST", resultat);
        assertEquals("2:2:EST", rover.executerCommandes(""));
    }

    @Test
    public void testAbandonParObstacle() {
        Grille grille = new Grille(100);
        grille.definirObstacles(Arrays.asList(new Position(0, 1)));
        MarsRover rover = new MarsRover(0, 0, Direction.NORD, grille);

        String resultat = rover.executerCommandes("f");
        assertEquals("O: 0:0:NORD", resultat);
        assertEquals("0:0:NORD", rover.executerCommandes(""));
    }

    @Test
    public void testEnroulement() {
        Grille grille = new Grille(100);
        MarsRover rover = new MarsRover(0, 0, Direction.SUD, grille);

        String resultat = rover.executerCommandes("f");
        assertEquals("0:99:SUD", resultat);
        assertEquals("0:99:SUD", rover.executerCommandes(""));
    }

    @Test
    public void testEnroulementHorizontal() {
        Grille grille = new Grille(100);
        MarsRover roverEst = new MarsRover(99, 0, Direction.EST, grille);
        String resultatEst = roverEst.executerCommandes("f");
        assertEquals("0:0:EST", resultatEst);
        assertEquals("0:0:EST", roverEst.executerCommandes(""));

        MarsRover roverOuest = new MarsRover(0, 0, Direction.OUEST, grille);
        String resultatOuest = roverOuest.executerCommandes("f");
        assertEquals("99:0:OUEST", resultatOuest);
        assertEquals("99:0:OUEST", roverOuest.executerCommandes(""));
    }
    
    
    
}
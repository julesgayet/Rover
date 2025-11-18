package fr.unilim.rover;

import java.util.ArrayList;
import java.util.List;

public class Grille {
    private final int taille;
    private final List<Position> obstacles;

    public Grille(int taille) {
        this.taille = taille;
        this.obstacles = new ArrayList<>();
    }

    public void definirObstacles(List<Position> obstacles) {
        this.obstacles.clear();
        if (obstacles != null) {
            this.obstacles.addAll(obstacles);
        }
    }

    public Position normaliser(Position p) {
        int newX = (p.abcisse() % taille + taille) % taille;
        int newY = (p.ordonnee() % taille + taille) % taille;
        return new Position(newX, newY);
    }

    public boolean contientObstacle(Position p) {
        return obstacles.contains(p);
    }
}
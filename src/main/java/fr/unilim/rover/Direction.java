package fr.unilim.rover;

public enum Direction {
    NORD(0, 1),
    EST(1, 0),
    SUD(0, -1),
    OUEST(-1, 0);

    private final int dx;
    private final int dy;

    Direction(int dx, int dy) {
        this.dx = dx;
        this.dy = dy;
    }

    public Direction tournerAGauche() {
        int index = (this.ordinal() + 3) % 4;
        return values()[index];
    }

    public Direction tournerADroite() {
        int index = (this.ordinal() + 1) % 4;
        return values()[index];
    }

    public Position avancerDepuis(Position courant) {
        return courant.deplacer(dx, dy);
    }

    public Position reculerDepuis(Position courant) {
        return courant.deplacer(-dx, -dy);
    }
}
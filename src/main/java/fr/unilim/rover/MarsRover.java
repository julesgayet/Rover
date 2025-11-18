package fr.unilim.rover;

public class MarsRover {
    private Position position;
    private Direction direction;
    private final Grille grille;

    public MarsRover(int x, int y, Direction direction, Grille grille) {
        this.grille = grille;
        this.direction = direction;
        this.position = grille.normaliser(new Position(x, y));
    }

    public String executerCommandes(String commandes) {
        if (commandes == null) commandes = "";
        for (char cmd : commandes.toCharArray()) {
            if (cmd == 'l') {
                direction = direction.tournerAGauche();
            } else if (cmd == 'r') {
                direction = direction.tournerADroite();
            } else if (cmd == 'f' || cmd == 'b') {
                Position prochainBrut = (cmd == 'f')
                    ? direction.avancerDepuis(position)
                    : direction.reculerDepuis(position);

                Position prochainSecurise = grille.normaliser(prochainBrut);

                if (grille.contientObstacle(prochainSecurise)) {
                    return "O: " + position.abcisse() + ":" + position.ordonnee() + ":" + direction;
                }

                this.position = prochainSecurise;
            }
        }
        return position.abcisse() + ":" + position.ordonnee() + ":" + direction;
    }
}
package Command;

import environnement.Jeu;
import forme.Cercle;

/**
 * Commande permettant de placer et creer un cercle
 */
public class CercleCreateCommand implements OperationCommand{
    private int x;
    private int y;
    private int rayon;
    private Cercle c;

    /**
     * Constructeur
     * @param x l'abscisse du centre du cercle
     * @param y l'ordonnée du centre du cercle
     * @param rayon le rayon du cercle
     */
    public CercleCreateCommand(int x, int y, int rayon){
        this.x = x;
        this.y = y;
        this.rayon = rayon;
    }
    
    @Override
    public void operate(Jeu jeu) {
        this.c = jeu.placerCercleJoueur(x, y, rayon);
    }

    @Override
    public void compensate(Jeu jeu) {
        if (this.c != null){
            jeu.removeFormeJoueur(this.c);
        }
        else{
            System.out.println("Erreur lors de la suppression du cercle");
        }
    }
    
}
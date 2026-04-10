package Command;

import environnement.Jeu;
import forme.Rectangle;
/**
 * Commande permettant de placer un rectangle
 */
public class RectCreateCommand implements OperationCommand{
    private int x;
    private int y;
    private int hauteur;
    private int largeur;

    private Rectangle r;
    /**
     * Constructeur de la commande de creation et de placement d'un rectangle
     * @param x l'abscisse du point en haut à gauche du rectangle
     * @param y l'ordonnée du point en haut à gauche du rectangle
     * @param hauteur la hauteur du rectangle
     * @param largeur la largueur du rectangle
     */
    public RectCreateCommand(int x, int y, int hauteur, int largeur){
        this.x = x;
        this.y = y;
        this.hauteur = hauteur;
        this.largeur = largeur;
    }
    
    @Override
    public void operate(Jeu jeu) {
        this.r = jeu.placerRectangleJoueur(x, y, hauteur, largeur);
    }

    @Override
    public void compensate(Jeu jeu) {
        if (this.r != null){
            jeu.removeFormeJoueur(this.r);
        }
        else{
            System.out.println("Erreur lors de la suppression du rectangle");
        }
    }
    
}

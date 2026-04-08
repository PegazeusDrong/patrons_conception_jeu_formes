package Command;

import environnement.Jeu;
import forme.Forme;
/**
 * Commande permettant de deplacer une forme
 */
public class MoveCommand implements OperationCommand {
    private int x_previous;
    private int y_previous;
    private int x_act;
    private int y_act;
    private Forme f;

    /**
     * Constructeur de la commande de mouvement 
     * @param x_act abscisse de la forme apres mouvement
     * @param y_act ordonnee de la forme apres mouvement
     * @param x_previous abscisse de la forme avant mouvement
     * @param y_previous ordonnee de la forme avant mouvement
     * @param f la forme
     */
    public MoveCommand(int x_act, int y_act, int x_previous, int y_previous, Forme f){
        this.x_act = x_act;
        this.y_act = y_act;
        this.x_previous = x_previous;
        this.y_previous = y_previous;
        this.f = f;
    }

    @Override
    public void operate(Jeu jeu) {
        this.f.setCoord(this.x_act, this.y_act);
    }


    @Override
    public void compensate(Jeu jeu) {
        this.f.setCoord(this.x_previous, this.y_previous);
    }
    
}

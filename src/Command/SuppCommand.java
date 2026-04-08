package Command;

import environnement.Jeu;
import forme.Forme;
/**
 * Commande permettant de supprimer une forme
 */
public class SuppCommand implements OperationCommand{
    private Forme f;
    
    /**
     * Constructeur de la commande de suppression
     * @param f la forme supprimée
     */
    public SuppCommand(Forme f){
        this.f = f;
    }
    @Override
    public void operate(Jeu jeu) {
        jeu.removeFormeJoueur(this.f);
    }
    @Override
    public void compensate(Jeu jeu) {
        jeu.addFormeJoueur(this.f);
    }
    
}

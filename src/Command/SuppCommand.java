package Command;

import environnement.Jeu;
import forme.Cercle;
import forme.Forme;
import forme.Rectangle;

public class SuppCommand implements OperationCommand{
    private Forme f;
    
    public SuppCommand(Forme f){
        this.f = f;
    }
    @Override
    public void operate(Jeu jeu) {
        jeu.removeFormeJoueur(f);
    }
    @Override
    public void compensate(Jeu jeu) {
        if (this.f instanceof Cercle){
            Cercle c = (Cercle) this.f;
            this.f = jeu.placerCercleJoueur(c.getX(), c.getY(), c.getRayon());
        }
        else if (this.f instanceof Rectangle){
            Rectangle r = (Rectangle) this.f;
            this.f = jeu.placerRectangleJoueur(r.getX(), r.getY(), r.getHauteur(), r.getLargeur());
        } 
        else{
            System.out.println("Erreur lors de la suppression de la forme");
        }
    }
    
}

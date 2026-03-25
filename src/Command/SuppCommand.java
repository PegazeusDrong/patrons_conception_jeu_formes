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
        jeu.removeFormeJoueur(this.f);
    }
    @Override
    public void compensate(Jeu jeu) {
        jeu.addFormeJoueur(this.f);
    }
    
}

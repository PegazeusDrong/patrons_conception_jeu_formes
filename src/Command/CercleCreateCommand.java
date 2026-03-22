package Command;

import environnement.Jeu;
import forme.Cercle;
import forme.Forme;

public class CercleCreateCommand implements OperationCommand{
    private int x;
    private int y;
    private int rayon;
    private Cercle c;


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
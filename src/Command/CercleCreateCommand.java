package Command;

import environnement.Jeu;

public class CercleCreateCommand implements OperationCommand{
    private int x;
    private int y;
    private int rayon;


    public CercleCreateCommand(int x, int y, int rayon){
        this.x = x;
        this.y = y;
        this.rayon = rayon;
    }
    
    @Override
    public void operate(Jeu jeu) {
        jeu.placerCercleJoueur(x, y, rayon);
    }

    @Override
    public void compensate(Jeu jeu) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'compensate'");
    }
    
}
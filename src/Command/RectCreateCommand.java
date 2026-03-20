package Command;

import environnement.Jeu;

public class RectCreateCommand implements OperationCommand{
    private int x;
    private int y;
    private int hauteur;
    private int largeur;


    public RectCreateCommand(int x, int y, int hauteur, int largeur){
        this.x = x;
        this.y = y;
        this.hauteur = hauteur;
        this.largeur = largeur;
    }
    
    @Override
    public void operate(Jeu jeu) {
        jeu.placerRectangleJoueur(x, y, hauteur, largeur);
    }

    @Override
    public void compensate(Jeu jeu) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'compensate'");
    }
    
}

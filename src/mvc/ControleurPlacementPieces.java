package mvc;

import java.awt.event.*;
import environnement.Jeu;
import forme.*;


public class ControleurPlacementPieces extends MouseAdapter implements MouseMotionListener {
    public static final int Mode_RECT = 0;
    public static final int Mode_CERCLE = 1;

    private int mode = Mode_RECT;

    private Jeu jeu;

    private int xDepart;
    private int yDepart;

    public ControleurPlacementPieces(Jeu jeu){
        this.jeu = jeu;
    }

    public void setMode(int mode){
        this.mode = mode;
    }

    @Override
    public void mousePressed(MouseEvent e){
        xDepart = e.getX();
        yDepart = e.getY();
    }

    @Override 
    public void mouseReleased(MouseEvent e){
        int xFin = e.getX();
        int yFin = e.getY();

        int largeur = Math.abs(xFin - xDepart);
        int hauteur = Math.abs(yFin - yDepart);

        int x = Math.min(xDepart,xFin);
        int y = Math.min(yDepart, yFin);

        if(mode == Mode_RECT){
            jeu.placerRectangleJoueur(x, y, hauteur, largeur);
        }
        else if(mode == Mode_CERCLE){
            int rayon = Math.max(largeur,hauteur);
            jeu.placerCercleJoueur(x, y, rayon);
        }

    }

    

}

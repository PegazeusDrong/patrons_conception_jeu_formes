package mvc;

import java.awt.event.*;
import environnement.Jeu;
import forme.*;


public class ControleurPlacementPieces extends MouseAdapter implements MouseMotionListener {
    public static final int Mode_RECT = 0;
    public static final int Mode_CERCLE = 1;

    private int mode = Mode_RECT; // remplacer ce truc par des STATES

    private Jeu jeu;

    private int xDepart;
    private int yDepart;

    private int xCourant;
    private int yCourant;
    private boolean placement = false;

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
        xCourant = xDepart;
        yCourant = yDepart;
        placement = true;
    }

    @Override 
    public void mouseReleased(MouseEvent e){
        placement = false;
        int xFin = e.getX();
        int yFin = e.getY();

        int largeur = Math.abs(xFin - xDepart);
        int hauteur = Math.abs(yFin - yDepart);

        int x;
        int y;

        if(mode == Mode_RECT){
            x = Math.min(xDepart,xFin);
            y = Math.min(yDepart, yFin);
            jeu.placerRectangleJoueur(x, y, hauteur, largeur);
        }
        else if(mode == Mode_CERCLE){
            x = (xDepart + xFin) / 2;
            y = (yDepart + yFin) / 2;
            int rayon = (int)Math.sqrt(Math.pow(xFin - xDepart,2) + Math.pow(yFin - yDepart,2));
            //int rayon = Math.max(largeur,hauteur);
            jeu.placerCercleJoueur(x, y, rayon /2);
        }

    }

    @Override
    public void mouseDragged(MouseEvent e){
        xCourant = e.getX();
        yCourant = e.getY();
        //mettre ici la fonction pour afficher la forme
    }

    

}

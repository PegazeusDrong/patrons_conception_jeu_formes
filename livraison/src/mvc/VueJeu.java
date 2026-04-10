package mvc;

import environnement.Jeu;
import forme.Rectangle;
import forme.*;
import javax.swing.*;
import java.awt.*;

/**
 * La vue du jeu
 */
public class VueJeu extends JPanel implements EcouteurModele{

    private Jeu jeu;
    private int h_DIM = 100;
    private int l_DIM = 100;
    private ControleurPlacementPieces controlPiece;
    /**
     * Constructeur de la vue du jeu
     * @param jeu le jeu
     */
    public VueJeu(Jeu jeu){
        this.jeu = jeu;
        this.h_DIM = jeu.getHauteurJeu();
        this.l_DIM = jeu.getLargeurJeu();
        setPreferredSize(new Dimension(h_DIM,l_DIM));

        setBorder(BorderFactory.createLineBorder(Color.BLACK,3));
    }

    @Override
    public void modeleMisAJour(){
        this.repaint();
        //this.paintComponent(this.getGraphics());
    }

    @Override
    public void paintComponent(Graphics g){
        super.paintComponent(g);
        if(jeu.getDraggedForme() != null){
            g.setColor(Color.LIGHT_GRAY);
            paintForme(g, jeu.getDraggedForme());
        }
        g.setColor(Color.RED);
        for (Forme obs : this.jeu.getFormesObstacles()){
            paintForme(g,obs);
        }
        g.setColor(Color.blue);
        for (Forme j : this.jeu.getFormesJoueurs()){
            paintForme(g,j);
        }
        g.setColor(Color.MAGENTA);
        for (Forme j : this.jeu.getFormesPerdus()){
            paintForme(g,j);
        }
        if(this.controlPiece != null){
            controlPiece.getMode().paint(g);
        }
    }

    /**
     * Defini le controleur de placement de piece cpp
     * @param cpp le controleur de pieces
     */
    public void setController(ControleurPlacementPieces cpp){
        this.controlPiece = cpp;
    }

    /**
     * Dessine la forme f sur g. Cette methode redirige vers la methode associé au type de la forme (Cercle ou Rectangle)
     * @param g g
     * @param f la forme (@see Forme)
     */
    private void paintForme(Graphics g, Forme f){
        if(f instanceof Rectangle){
            paintForme(g, (Rectangle)f);
        }
        else if(f instanceof Cercle){
            paintForme(g, (Cercle)f);
        }
    }

    /**
     * Dessine le rectangle r sur g
     * @param g g
     * @param r le rectacngle (@see Rectangle)
     */
    private void paintForme(Graphics g,Rectangle r){
        g.fillRect(r.getX(), r.getY(), r.getLargeur(), r.getHauteur());
    }

    /**
     * Dessine le cercle c sur g
     * @param g g
     * @param c le cercle (@see Cercle)
     */
    private void paintForme(Graphics g,Cercle c){
        int r = (int)c.getRayon();
        g.fillOval(c.getX() - r, c.getY() - r, 2* (int)r, 2*(int)r);
    }


}

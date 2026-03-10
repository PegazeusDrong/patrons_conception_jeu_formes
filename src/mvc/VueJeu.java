package mvc;

import environnement.Jeu;
import forme.Rectangle;
import forme.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.event.ActionEvent.*;


public class VueJeu extends JPanel implements EcouteurModele{

    private Jeu jeu;
    private int DIM = 100;
    
    public VueJeu(Jeu jeu){
        this.jeu = jeu;
    }

    public void modeleMisAJour(){
        this.paintComponent(this.getGraphics());
    }

    @Override
    public void paintComponent(Graphics g){
        setPreferredSize(new Dimension(DIM,DIM));
        g.setColor(Color.RED);
        for (Forme obs : this.jeu.getFormesObstacles()){
            paintForme(g,obs);
        }
        g.setColor(Color.blue);
        for (Forme j : this.jeu.getFormesJoueurs()){
            paintForme(g,j);
        }
    }

    private void paintForme(Graphics g, Forme f){
        if(f instanceof Rectangle){
            paintForme(g, (Rectangle)f);
        }
        else if(f instanceof Cercle){
            paintForme(g, (Cercle)f);
        }
    }

    private void paintForme(Graphics g,Rectangle r){
        g.fillRect(r.getX() * 2, r.getY() * 2, r.getLargeur() * 2, r.getHauteur() * 2);
    }

    private void paintForme(Graphics g,Cercle c){
        g.fillOval(c.getX() * 2, c.getY() * 2, (int)c.getRayon() * 2, (int)c.getRayon() * 2);
    }


}

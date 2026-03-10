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
    private int h_DIM = 100;
    private int l_DIM = 100;

    public VueJeu(Jeu jeu){
        this.jeu = jeu;
        this.h_DIM = jeu.getHauteurJeu();
        this.l_DIM = jeu.getLargeurJeu();

        setBorder(BorderFactory.createLineBorder(Color.BLACK,3));
    }

    public void modeleMisAJour(){
        this.paintComponent(this.getGraphics());
    }

    @Override
    public void paintComponent(Graphics g){
        setPreferredSize(new Dimension(h_DIM,l_DIM));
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
        g.fillRect(r.getX(), r.getY(), r.getLargeur(), r.getHauteur());
    }

    private void paintForme(Graphics g,Cercle c){
        g.fillOval(c.getX(), c.getY(), (int)c.getRayon(), (int)c.getRayon());
    }


}

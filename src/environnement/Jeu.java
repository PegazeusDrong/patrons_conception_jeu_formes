package environnement;

import forme.*;
import mvc.*;
import java.util.*;

public class Jeu extends AbstractModeleEcoutable{

    private GroupeFormes formesObstacles;
    private GroupeFormes formesJoueur;

    private int nbRectanglesJoueur;
    private int nbCerclesJoueur;

    private int hauteurJeu = 100;
    private int largeurJeu = 100;

    
    public Jeu(){
        this.formesObstacles = new GroupeFormes();
        this.init();
    }

    // public Jeu(GroupeFormes formesObstacles){
    //     this.formesObstacles = formesObstacles;
    //     this.init();
    // }

    private void init(){
        this.formesJoueur = new GroupeFormes();
        this.nbRectanglesJoueur = 2;
        this.nbCerclesJoueur = 2;
        genererObstacles();
    }

    private void genererObstacles(){
        this.genererObstacles(2,2);
    }
    private void genererObstacles(int nbRectangle,int nbCercles){
        // pt gerer les non colisions entre les pieces obstacles
        // séparer en une strategie plus tard via le pattern eponyme
        for(int i = 0;i < nbRectangle;i++){
            int randomHauteur = (int)(Math.random() * (hauteurJeu / 2));
            int randomLargeur = (int)(Math.random() * (largeurJeu / 2));
            int randomX = (int)(Math.random() * (largeurJeu - randomLargeur));
            int randomY = (int)(Math.random() * (hauteurJeu - randomHauteur));
            Rectangle r = new Rectangle(randomX,randomY,randomHauteur,randomLargeur);
            this.formesObstacles.addForme(r);
        }
        for(int j = 0;j < nbCercles;j++){
            int randomRayon = (int)(Math.random() * (Math.min(hauteurJeu,largeurJeu) / 2));
            int randomX = (int)(Math.random() * (largeurJeu - randomRayon));
            int randomY = (int)(Math.random() * (hauteurJeu - randomRayon));
            Cercle c = new Cercle(randomX, randomY, randomRayon);
            this.formesObstacles.addForme(c);
        }
    }

    public void afficheObstacles(){
        this.formesObstacles.afficheListeFormes();
    }

    public void placerCercleJoueur(int x,int y, int rayon){
        if(this.nbCerclesJoueur > 0){
            Cercle c = new Cercle(x, y, rayon);
            this.formesJoueur.addForme(c);
            this.nbCerclesJoueur--;
        }
    }

    public void placerRectangleJoueur(int x,int y,int h,int l){
        if(this.nbRectanglesJoueur > 0){
            Rectangle r = new Rectangle(x, y, h, l);
            this.formesJoueur.addForme(r);
            this.nbRectanglesJoueur--;
        } 
    }

    public double getScore(){
        return this.formesObstacles.getAireTotale();
    }

    
    // fonction vérification piece valide (+ potentielle suppression ?)

    

    ///////////////
    /// Getters ///
    ///////////////

    public List<Forme> getFormesJoueurs(){
        return this.formesJoueur.getFormes();
    }

    public List<Forme> getFormesObstacles(){
        return this.formesObstacles.getFormes();
    }
}
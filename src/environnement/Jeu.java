package environnement;

import forme.*;
import mvc.*;
import java.util.*;

public class Jeu extends AbstractModeleEcoutable{

    private GroupeFormes formesObstacles;
    private GroupeFormes formesJoueur;
    private GroupeFormes formesPerdus;

    private int nbRectanglesJoueur;
    private int nbCerclesJoueur;

    private int hauteurJeu = 100;
    private int largeurJeu = 100;

    private boolean estJeuFini = false;

    // gestion d'une piece a placer (mode dragged)
    private Forme draggedForme = null;

    
    public Jeu(){
        this.formesObstacles = new GroupeFormes();
        this.init();
    }

    public Jeu(int hauteurJeu,int largeurJeu){
        this.hauteurJeu = hauteurJeu;
        this.largeurJeu = largeurJeu;
        this.formesObstacles = new GroupeFormes();
        this.init();
    }

    // public Jeu(GroupeFormes formesObstacles){
    //     this.formesObstacles = formesObstacles;
    //     this.init();
    // }

    private void init(){
        this.formesPerdus = new GroupeFormes();
        this.formesJoueur = new GroupeFormes();
        this.nbRectanglesJoueur = 2;
        this.nbCerclesJoueur = 2;
        genererObstacles();
        this.fireChangement();
    }

    private void genererObstacles(){
        this.genererObstacles(2,4);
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

    ////
    // gestion de placement des formes
    
        public void addFormeJoueur(Forme f) {
                if (this.formesJoueur.isPlacable(f)){
                this.formesJoueur.addForme(f);
                if (f instanceof Cercle){
                    this.nbCerclesJoueur--;
                }
                if (f instanceof Rectangle){
                    this.nbRectanglesJoueur--;
                }
                this.fireChangement();
            }

    }
        
    public Cercle placerCercleJoueur(int x,int y, double rayon){
        if(this.nbCerclesJoueur > 0){
            if(rayon >= 1){
                Cercle c = new Cercle(x, y, rayon);
                if(this.formesJoueur.isPlacable(c)){
                    this.formesJoueur.addForme(c);
                    this.nbCerclesJoueur--;
                    this.fireChangement();
                }
                detectFin();
                return c;
            }            
        }
        return null;
    }

    public void removeFormeJoueur(Forme f){
        this.formesJoueur.delForme(f);
        if (f instanceof Cercle){
            this.nbCerclesJoueur++;
        }
        if (f instanceof Rectangle){
            this.nbRectanglesJoueur++;
        }
        this.fireChangement();
    }

    public Forme removeFormeJoueur(int x, int y){
        Forme f = this.formesJoueur.delForme(x, y);
        if (f instanceof Cercle){
            this.nbCerclesJoueur++;
        }
        if (f instanceof Rectangle){
            this.nbRectanglesJoueur++;
        }
        this.fireChangement();
        return f;
    }

    public Forme getFormeJoueur(int x, int y){
        return this.formesJoueur.getFormeWithCoor(x, y);
    }

    public boolean isPlacable(Forme f){
        return this.formesJoueur.isPlacable(f);
    }
    
    public Rectangle placerRectangleJoueur(int x,int y,int h,int l){
        if(this.nbRectanglesJoueur > 0){
            if(h >= 1 && l >= 1){
                Rectangle r = new Rectangle(x, y, h, l);
                if(this.formesJoueur.isPlacable(r)){
                    this.formesJoueur.addForme(r);
                    this.nbRectanglesJoueur--;
                    this.fireChangement();
                }
                detectFin();
                return r;
            }  
        } 
        return null;
    }

    private void detectFin(){
        if(!canPlayerPlay()){
            System.out.println("Fin du jeu détecté, on passe au score !");
            this.getScore();
            this.fireChangement();
        }
    }

    public double getScore(){

        Set<Forme> aSupprimer = new HashSet<>();

        for (Forme f : this.formesJoueur.getFormes()){
            for(Forme obs : this.formesObstacles.getFormes()){
                if(obs.touch(f)){
                    aSupprimer.add(f);
                    this.formesPerdus.addForme(f);
                    System.out.println("piece effacee");
                    continue;
                }
            }
        }
        for(Forme f : aSupprimer){
            this.formesJoueur.delForme(f);
        }

        this.estJeuFini = true;
        

        double score = this.formesObstacles.getAireTotale();
        System.out.println(score);
        return score;
    }

    public boolean canPlayerPlay(){
        if(this.nbCerclesJoueur == 0 && this.nbRectanglesJoueur == 0){
            return false;
        }
        return true;

    }

    public void setDraggedRect(int x,int y,int hauteur,int largeur){
        this.draggedForme = new Rectangle(x, y, hauteur, largeur);
        this.fireChangement();
    }

    public void setDraggedCercle(int x,int y,double rayon){
        this.draggedForme = new Cercle(x, y, rayon);
        this.fireChangement();
    }

    public void setDraggedNull(){
        this.draggedForme = null;
        this.fireChangement();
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

    public List<Forme> getFormesPerdus(){
        return this.formesPerdus.getFormes();
    }

    public int getHauteurJeu(){
        return this.hauteurJeu;
    }

    public int getLargeurJeu(){
        return this.largeurJeu;
    }

    public int getNbRectanglesJoueur(){
        return this.nbRectanglesJoueur;
    }

    public int getNbCerclesJoueur(){
        return this.nbCerclesJoueur;
    }

    public boolean getEstJeuFini(){
        return this.estJeuFini;
    }

    public Forme getDraggedForme(){
        return this.draggedForme;
    }

}
package environnement;

import forme.*;
import mvc.*;
import java.util.*;
import StrategyPlacement.*;

/**
 * Le Jeu
 */
public class Jeu extends AbstractModeleEcoutable{

    private GroupeFormes formesObstacles;
    private GroupeFormes formesJoueur;
    private GroupeFormes formesPerdus;

    private int nbRectanglesJoueur;
    private int nbCerclesJoueur;

    private int hauteurJeu = 1000;
    private int largeurJeu = 1000;

    private boolean estJeuFini = false;

    // gestion d'une piece a placer (mode dragged)
    private Forme draggedForme = null;

    private StrategyPlacement strategy = new RandomStrategyPlacement();

    /**
     * Constructeur par defaut du jeu
     */
    public Jeu(){
        this.formesObstacles = new GroupeFormes();
        this.init();
    }

    /**
     * Constructeur du jeu avec hauteur et largeur defini
     * @param hauteurJeu hauteur de la fenetre du jeu
     * @param largeurJeu largeur de la fenetre du jeu
     */
    public Jeu(int hauteurJeu,int largeurJeu){
        this.hauteurJeu = hauteurJeu;
        this.largeurJeu = largeurJeu;
        this.formesObstacles = new GroupeFormes();
        this.init();
    }

    /**
     * Constructeur du jeu avec une strategie de placement
     * @param str la strategie de placement
     */
    public Jeu(StrategyPlacement str){
        this.formesObstacles = new GroupeFormes();
        this.strategy = str;
        this.init();
    }

    /**
     * Initialise le jeu avec 2 Rectangles et 2 Cercles à placer pour le joueur
     */
    private void init(){
        this.formesPerdus = new GroupeFormes();
        this.formesJoueur = new GroupeFormes();
        this.nbRectanglesJoueur = 2;
        this.nbCerclesJoueur = 2;
        genererObstacles();
        this.fireChangement();
    }

    /**
     * Genere les obstacles (les formes de l'ordinateur) selon la strategie
     */
    private void genererObstacles(){
        this.strategy.execute(this);
    }

    /**
     * Affiche les obstacles
     */
    public void afficheObstacles(){
        this.formesObstacles.afficheListeFormes();
    }

    /**
     * Ajoute une forme au groupe du joueur si elle est placable
     * @param f
     */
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

    /**
     * Ajoute une forme au groupe des obstacles
     * @param f une forme
     */
    public void addFormeObstacles(Forme f) {
        if (this.formesObstacles.isPlacable(f)){
            this.formesObstacles.addForme(f);
            this.fireChangement();
        }

    }
        
    /**
     * place un cercle en fonction du centre (x, y) et du rayon pour le joueur si le nombre de cercle restant le permet et si le cercle est placable
     * @param x l'abscisse du centre
     * @param y l'ordonnée du centre
     * @param rayon le rayon du cercle
     * @return le cercle placé ou null si le cercle ne peut pas etre placé
     */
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

    /**
     * Supprime la forme f du groupe du joueur
     * @param f la forme à supprimer
     */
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

    /**
     * Supprime la forme au coordonnées (x, y) du groupe du joueur
     * @param x l'abscisse d'un point dans la forme
     * @param y l'ordonnée d'un point dans la forme
     * @return la forme supprimée
     */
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

    /**
     * Renvoie la forme au coordonnées (x, y) du groupe du joueur
     * @param x l'abscisse d'un point dans la forme
     * @param y l'ordonnée d'un point dans la forme
     * @return la forme contenant les coordonnées (x, y)
     */
    public Forme getFormeJoueur(int x, int y){
        return this.formesJoueur.getFormeWithCoor(x, y);
    }

    /**
     * Renvoie la placabilité de la forme f pour le joueur
     * @param f la forme
     * @return true si la forme est placable
     */
    public boolean isPlacable(Forme f){
        return this.formesJoueur.isPlacable(f);
    }
    /**
     * place un rectangle en fonction des coordonnées (x, y), de la hauteur (h) et de la largeur (l) pour le joueur si le nombre de rectangle restant le permet et si le rectangle est placable
     * @param x l'abscisse du point en haut à gauche du rectangle
     * @param y l'ordonnée du point en haut à gauche du rectangle
     * @param h la hauteur du rectangle
     * @param l la largueur du rectangle
     * @return le rectangle placé ou null si le rectangle ne peut pas etre placé
     */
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

    /**
     * Detecte si le jeu est fini et, si oui, passe au score
     */
    private void detectFin(){
        if(!canPlayerPlay()){
            System.out.println("Fin du jeu détecté, on passe au score !");
            this.getScore();
            this.fireChangement();
        }
    }

    /**
     * calcule et renvoie le score du joueur
     * @return Le score
     */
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

    /**
     * verifie si le joueur peut encore jouer par rapport à ses formes non placées restantes
     * @return true si le joueur peut encore jouer false sinon
     */
    public boolean canPlayerPlay(){
        if(this.nbCerclesJoueur == 0 && this.nbRectanglesJoueur == 0){
            return false;
        }
        return true;

    }


    /**
     * Supprime la forme draggée (fonction plus utilisée)
     * @deprecated
     */
    public void setDraggedNull(){
        this.draggedForme = null;
        this.fireChangement();
    }

    ///////////////
    /// Getters ///
    ///////////////

    /**
     * Renvoie la liste des formes du joueurs
     * @return la liste des formes du joueurs
     */
    public List<Forme> getFormesJoueurs(){
        return this.formesJoueur.getFormes();
    }

    /**
     * Renvoie la liste des formes des obstacles
     * @return la liste des formes des obstacles
     */
    public List<Forme> getFormesObstacles(){
        return this.formesObstacles.getFormes();
    }

    /**
     * Renvoie la liste des formes perdues
     * @return la liste des formes perdues
     */
    public List<Forme> getFormesPerdus(){
        return this.formesPerdus.getFormes();
    }

    /**
     * Renvoie la hauteur du jeu
     * @return la hauteur du jeu
     */
    public int getHauteurJeu(){
        return this.hauteurJeu;
    }

    /**
     * Renvoie la largeur du jeu
     * @return la largeur du jeu
     */
    public int getLargeurJeu(){
        return this.largeurJeu;
    }

    /**
     * Renvoie le nombre de rectangles restants pour le joueur
     * @return le nombre de rectangles restants pour le joueur
     */
    public int getNbRectanglesJoueur(){
        return this.nbRectanglesJoueur;
    }

    /**
     * Renvoie le nombre de cercles restants pour le joueur
     * @return le nombre de cercles restants pour le joueur
     */
    public int getNbCerclesJoueur(){
        return this.nbCerclesJoueur;
    }

    /**
     * Renvoie si le jeu est fini
     * @return true si le jeu est fini false sinon
     */
    public boolean getEstJeuFini(){
        return this.estJeuFini;
    }

    /**
     * Renvoie la forme draggée
     * @return la forme draggée
     * @deprecated
     */
    public Forme getDraggedForme(){
        return this.draggedForme;
    }

}
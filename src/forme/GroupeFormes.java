package forme;

import java.util.*;

import mvc.AbstractModeleEcoutable;
/**
 * Groupe de formes (Ordinateur ou Joueur)
 */
public class GroupeFormes extends AbstractModeleEcoutable{

    private List<Forme> listeFormes;

    /**
     * Constructeur par defaut de GroupeFormes
     */
    public GroupeFormes(){
        this.listeFormes = new ArrayList<Forme>();
    }

    /**
     * Ajoute une forme au groupe
     * @param f la forme à ajouter
     */
    public void addForme(Forme f){
        if(this.isPlacable(f)){
            this.listeFormes.add(f);
        }
    }

    /**
     * Supprime une forme du groupe
     * @param f la forme à supprimer
     */
    public void delForme(Forme f){
        this.listeFormes.remove(f);
    }

    /**
     * Supprime une forme du groupe à partir de ses coordonnées
     * @param x l'abscisse d'un point de la forme
     * @param y l'ordonnée d'un point de la forme
     * @return La forme supprimée
     */
    public Forme delForme(int x, int y){
        Forme f = this.getFormeWithCoor(x, y);
        this.listeFormes.remove(f);
        return f;
    }

    /**
     * Affiche toutes les formes du groupe
     */
    public void afficheListeFormes(){
        for(Forme f : this.listeFormes){
            f.afficheForme();
        }
    }
    /**
     * Calcule l'aire totale des formes du groupe (et donc le score)
     * @return L'aire totale
     */
    public double getAireTotale(){
        double somme = 0;
        for(Forme f :this.listeFormes){
            somme += f.getAire();
        }
        return somme;
    }

    /**
     * Renvoie la liste des formes
     * @return La liste des formes
     */
    public List<Forme> getFormes(){
        return this.listeFormes;
    }

    /**
     * Indique si la forme est touché par une autre forme du meme groupe, et donc implacable
     * @param f la forme
     * @return true si placable et placé false sinon
     */
    public boolean isPlacable(Forme f){
        for (Forme f2 : this.listeFormes){
            if(f.touch(f2)){
                System.out.println("piece impossible a poser !");
                System.out.println("impossible entre : "+ f + " et " + f2);
                return false;
            }
        }
        System.out.println("pièce posée !");
        return true;
    }

    /**
     * Renvoie la forme au coordonnées (x,y)
     * @param x l'abscisse d'un point dans la forme
     * @param y l'ordonnée d'un point dans la forme
     * @return La forme au coordonnées (x,y)
     */

    public Forme getFormeWithCoor(int x, int y){
        for(Forme f : this.listeFormes){
            if(f.contient(x, y)){
                return f;
            }
        }
        return null;
    }
    

}

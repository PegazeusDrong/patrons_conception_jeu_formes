package forme;

import mvc.ModeleEcoutable;

/**
 * Interface des formes
 */
public interface Forme extends ModeleEcoutable{
    /**
     * Affiche, pour le MVC, les coordonnées et la taille de la forme
     * 
     */
    public void afficheForme();
    /**
     * Indique si la forme est touché par la forme f. Cette methode redirige vers la methode touche associé au type de la forme
     * @param f la forme
     * @return True si touché False sinon
     */
    public boolean touch(Forme f);
    /**
     * Calcule et renvoie l'aire de la forme
     * @return L'aire (au format double)
     */
    public double getAire();
    /**
     * Affiche les coordonnées et la taille de la forme
     * @return Une chaîne de caractères contenant les coordonnées et la taille de la forme
     */
    public String toString();
    /**
     * Indique si la forme contient le point (x,y) en elle
     * @param x l'abscisse du point
     * @param y l'ordonnée du point
     * @return True si le point est contenu False sinon
     */
    public boolean contient(int x, int y);
    /**
     * Modifie les coordonnées de la forme
     * @param x l'abscisse de la forme
     * @param y l'ordonnée de la forme
     */
    public void setCoord(int x, int y);
    /**
     * Renvoie l'absisse de la forme
     * @return L'absisse
     */
    public int getX();
    /**
     * Renvoie l'ordonnée de la forme
     * @return L'ordonnée   
     */
    public int getY();

}
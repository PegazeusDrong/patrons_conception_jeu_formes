package forme;

import mvc.AbstractModeleEcoutable;

/**
 * Cercle
 */
public class Cercle extends AbstractModeleEcoutable implements Forme{
    
    private double rayon;
    private int x;
    private int y;

    /**
     * Constructeur de Cercle
     * @param x l'abscisse du centre du cercle
     * @param y l'ordonnée du centre du cercle
     * @param rayon le rayon du cercle
     */
    public Cercle(int x,int y, double rayon){
        this.x = x;
        this.y = y;
        this.rayon = rayon;
    }

    @Override
    public void afficheForme(){
        System.out.println("cercle de centre ("+this.x+','+this.y+") et de rayon "+this.rayon);
    }

    @Override
    public String toString(){
        return "cercle de centre ("+this.x+','+this.y+") et de rayon "+this.rayon;
    }

    
    @Override
    public boolean touch(Forme f){
        if (f instanceof Rectangle){
            return this.touch((Rectangle)f);
        }
        else if (f instanceof Cercle){
            return this.touch((Cercle) f);
        }
        return false;
    }
    
    /**
     * Indique si la forme est touché par le cercle c. 
     * @param c un cercle
     * @return True si touché False sinon
     */
    public boolean touch(Cercle c){
        double dist = Math.sqrt(Math.pow(this.x - c.getX(),2) + Math.pow(this.y - c.getY(),2));
        //System.out.println("distance entre les cercles : " + dist);
        if(dist > (c.getRayon() + this.rayon)){
            return false;
        }
        return true;
    }

    /**
     * Indique si la forme est touché par le rectangle r
     * @param r un rectangle
     * @return True si touché False sinon
     */
    public boolean touch(Rectangle r){

        int cx = this.x;      // centre du cercle
        int cy = this.y;
        double ray = this.rayon;

        int rectX1 = r.getX();      // coin haut gauche
        int rectY1 = r.getY();

        int rectX2 = r.getXBD();    // coin bas droit
        int rectY2 = r.getYBD();

        // point du rectangle le plus proche du centre du cercle
        int closestX = Math.max(rectX1, Math.min(cx, rectX2));
        int closestY = Math.max(rectY1, Math.min(cy, rectY2));

        int dx = cx - closestX;
        int dy = cy - closestY;

        return dx*dx + dy*dy <= ray*ray;
    }

    
    
    ///////////////////////
    /// getters
    //////////////////////
    @Override
    public double getAire(){
        return Math.PI * Math.pow(this.rayon,2); 
    }
    
    @Override
    public int getX(){
        return this.x;
    }

    @Override
    public int getY(){
        return this.y;
    }

    /**
     * Renvoie le rayon du cercle
     * @return Le rayon
     */
    public double getRayon(){
        return this.rayon;
    }

    ////////////////////////
    ///  setters
    ////////////////////////

    @Override
    public void setCoord(int x, int y){
        this.x = x;
        this.y = y;
        this.fireChangement();
    }

    /**
     * Modifie le rayon du cercle
     * @param rayon Le rayon du cercle
     */
    public void setRayon(int rayon){
        this.rayon = rayon;
        this.fireChangement();
    }

    @Override
    public boolean contient(int x, int y) {
        // System.out.println("Forme cercle cliquée");
        return Math.pow(x - this.getX(),2) + Math.pow(y - this.getY(),2) <= Math.pow(this.getRayon(),2);
    }
    
}

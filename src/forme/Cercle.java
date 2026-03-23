package forme;

import mvc.AbstractModeleEcoutable;

public class Cercle extends AbstractModeleEcoutable implements Forme{
    
    private double rayon;
    private int x;
    private int y;

    public Cercle(int x,int y, double rayon){
        this.x = x;
        this.y = y;
        this.rayon = rayon;
    }


    public void afficheForme(){
        System.out.println("cercle de centre ("+this.x+','+this.y+") et de rayon "+this.rayon);
    }

    public String toString(){
        return "cercle de centre ("+this.x+','+this.y+") et de rayon "+this.rayon;
    }

    
    public boolean touch(Cercle f){
        double dist = Math.sqrt(Math.pow(this.x - f.getX(),2) + Math.pow(this.y - f.getY(),2));
        //System.out.println("distance entre les cercles : " + dist);
        if(dist > (f.getRayon() + this.rayon)){
            return false;
        }
        return true;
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

    public double getAire(){
        return Math.PI * Math.pow(this.rayon,2); 
    }
    


    ///////////////////////
    /// getters
    //////////////////////
    
    public int getX(){
        return this.x;
    }

    public int getY(){
        return this.y;
    }

    public double getRayon(){
        return this.rayon;
    }

    ////////////////////////
    ///  setters
    ////////////////////////

    public void setCoord(int x, int y){
        this.x = x;
        this.y = y;
        this.fireChangement();
    }

    public void setRayon(int rayon){
        this.rayon = rayon;
        this.fireChangement();
    }


    @Override
    public boolean contient(int x, int y) {
        System.out.println("Forme cercle cliquée");
        return Math.pow(x - this.getX(),2) + Math.pow(y - this.getY(),2) <= Math.pow(this.getRayon(),2);
    }
    
}

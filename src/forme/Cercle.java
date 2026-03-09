package forme;

import java.util.*;

public class Cercle implements Forme{
    
    private int rayon;
    private int x;
    private int y;

    public Cercle(int x,int y, int rayon){
        this.x = x;
        this.y = y;
        this.rayon = rayon;
    }


    public void afficheForme(){
        System.out.println("cercle de centre ("+this.x+','+this.y+") et de rayon "+this.rayon);
    }

    public boolean touch(Cercle f){
        double dist = Math.sqrt(Math.pow(this.x - f.getX(),2) + Math.pow(this.y - f.getY(),2));
        System.out.println("distance entre les cercles : " + dist);
        if(dist > (f.getRayon() + this.rayon)){
            return false;
        }
        return true;
    }

    public boolean touch(Rectangle r){
        /// Calcul du point du rectangle le plus proche du cercle
        int bestX;
        int bestY; 
        
        if(this.getX() < r.getX()){
            bestX = r.getX();
        }
        else if(this.getX() > r.getXBD()){
            bestX = r.getXBD();
        }
        else{
            bestX = this.getX();
        }

        if(this.getY() < r.getY()){
            bestY = r.getY();
        }
        else if(this.getY() > r.getYBD()){
            bestY = r.getYBD();
        }
        else{
            bestY = this.getY();
        }

        double dist = Math.sqrt(Math.pow(bestX - this.getX(),2) + Math.pow(bestY - this.getY(),2));

        if(dist <= this.getRayon()){
            return true;
        }
        return false;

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
    }

    public void setRayon(int rayon){
        this.rayon = rayon;
    }
    
}

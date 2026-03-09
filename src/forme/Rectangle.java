package forme;
public class Rectangle implements Forme{
    private int hg_x;
    private int hg_y;
    private int hauteur;
    private int largeur;


    public Rectangle(int hg_x,int hg_y, int hauteur,int largeur){
        this.hg_x = hg_x;
        this.hg_y = hg_y;
        this.hauteur = hauteur;
        this.largeur = largeur;
    }

    

    public void afficheForme(){
        System.out.println("Rectangle de point haut gauche ("+ this.hg_x
        + ","+ this.hg_y +"), de hauteur "+this.hauteur+" et de largeur "+this.largeur);
    }


    public boolean touch(Cercle c){
        /// Calcul du point du rectangle le plus proche du cercle
        int bestX;
        int bestY; 
        
        if(c.getX() < this.getX()){
            bestX = this.getX();
        }
        else if(c.getX() > this.getXBD()){
            bestX = this.getXBD();
        }
        else{
            bestX = c.getX();
        }

        if(c.getY() < this.getY()){
            bestY = this.getY();
        }
        else if(c.getY() > this.getYBD()){
            bestY = this.getYBD();
        }
        else{
            bestY = c.getY();
        }

        double dist = Math.sqrt(Math.pow(bestX - c.getX(),2) + Math.pow(bestY - c.getY(),2));

        if(dist <= c.getRayon()){
            return true;
        }
        return false;

    }

    public boolean touch(Rectangle r){
        if(this.getXBD() <= r.getX() | this.getX() >= r.getXBD()| this.getYBD() <= r.getY()|this.getY() >= r.getYBD()){
            return false;
        }
        return true;
    }

    public int getXBD(){
        return this.hg_x + this.largeur;
    }

    public int getYBD(){
        return this.hg_y + this.hauteur;
    }

    public double getAire(){
        return this.hauteur * this.largeur;
    }




    //////////////
    ///  setters
    /////////////
    
    public void setCoord(int hg_x,int hg_y){
        this.hg_x = hg_x;
        this.hg_y = hg_y;
    }

    public void setHauteur(int hauteur){
        this.hauteur = hauteur;
    }

    public void setLargeur(int largeur){
        this.largeur = largeur;
    }

    /////////////
    /// getters
    //////////////

    public int getX(){
        return this.hg_x;
    }

    public int getY(){
        return this.hg_y;
    }

    public int getHauteur(){
        return this.hauteur;
    }

    public int getLargeur(){
        return this.largeur;
    }

}

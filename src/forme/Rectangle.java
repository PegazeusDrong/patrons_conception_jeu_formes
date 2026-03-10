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


    public boolean touch(Cercle c){
        int cx = c.getX(); // centre du cercle
        int cy = c.getY();
        int r = c.getRayon();

        int rectX1 = this.hg_x;
        int rectY1 = this.hg_y;
        int rectX2 = this.hg_x + this.largeur;
        int rectY2 = this.hg_y + this.hauteur;

        // point le plus proche du centre du cercle
        int closestX = Math.max(rectX1, Math.min(cx, rectX2));
        int closestY = Math.max(rectY1, Math.min(cy, rectY2));

        double dx = cx - closestX;
        double dy = cy - closestY;

        return (dx*dx + dy*dy) <= (r*r);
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

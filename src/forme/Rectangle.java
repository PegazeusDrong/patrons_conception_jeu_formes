package forme;


import mvc.AbstractModeleEcoutable;

public class Rectangle extends AbstractModeleEcoutable implements Forme{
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

    public String toString(){
        return "Rectangle de point haut gauche ("+ this.hg_x
        + ","+ this.hg_y +"), de hauteur "+this.hauteur+" et de largeur "+this.largeur;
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

        int cx = c.getX();      // centre du cercle
        int cy = c.getY();
        double ray = c.getRayon();

        int rectX1 = this.hg_x;      // coin haut gauche
        int rectY1 = this.hg_y;

        int rectX2 = this.getXBD();    // coin bas droit
        int rectY2 = this.getYBD();

        // point du rectangle le plus proche du centre du cercle
        int closestX = Math.max(rectX1, Math.min(cx, rectX2));
        int closestY = Math.max(rectY1, Math.min(cy, rectY2));

        int dx = cx - closestX;
        int dy = cy - closestY;

        return dx*dx + dy*dy <= ray*ray;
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
        this.fireChangement();
    }

    public void setHauteur(int hauteur){
        this.hauteur = hauteur;
        this.fireChangement();
    }

    public void setLargeur(int largeur){
        this.largeur = largeur;
        this.fireChangement();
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



    @Override
    public boolean contient(int x, int y) {
        System.out.println("Forme rectangle cliquée");
        return this.hg_x <= x && x <= this.getXBD() && this.hg_y <= y && y <= this.getYBD();
    }

}

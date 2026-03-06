package forme;

public class Cercle implements Forme{
    
    private float rayon;
    private int x;
    private int y;

    public Cercle(int x,int y, float rayon){
        this.x = x;
        this.y = y;
        this.rayon = rayon;
    }

    public void move(int x, int y){
        this.x = x;
        this.y = y;
    }

    public void setRayon(float rayon){
        this.rayon = rayon;
    }

    public void afficheForme(){
        System.out.println("cercle de centre ("+this.x+','+this.y+") et de rayon "+this.rayon);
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

    public float getRayon(){
        return this.rayon;
    }
}

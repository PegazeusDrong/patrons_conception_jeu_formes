package forme;
public class Rectangle implements Forme{
    private int hg_x;
    private int bd_x;
    private int hg_y;
    private int bd_y;


    public Rectangle(int hg_x,int hg_y, int bd_x,int bd_y){
        this.bd_x = bd_x;
        this.bd_y = bd_y;
        this.hg_x = hg_x;
        this.hg_y = hg_y;
    }

    public void setCoord(int hg_x,int hg_y, int bd_x,int bd_y){
        this.bd_x = bd_x;
        this.bd_y = bd_y;
        this.hg_x = hg_x;
        this.hg_y = hg_y;
    }

    public void afficheForme(){
        System.out.println("Rectangle de point haut gauche ("+ this.hg_x
        + ","+ this.hg_y +") et bas droit de ("+this.bd_x+","+this.bd_y+")");
    }
}

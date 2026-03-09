package forme;
public interface Forme {
    public void afficheForme();
    public boolean touch(Cercle f);
    public boolean touch(Rectangle r);
    public double getAire();
}
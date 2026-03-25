package forme;

import mvc.ModeleEcoutable;

public interface Forme extends ModeleEcoutable{
    public void afficheForme();
    public boolean touch(Forme f);
    public double getAire();
    public String toString();
    public boolean contient(int x, int y);
    public void setCoord(int x, int y);
}
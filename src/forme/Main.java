package forme;

public class Main {
    public static void main(String[] args) {
            GroupeFormes gf = new GroupeFormes();
            gf.addForme(new Cercle(4,4,2));
            gf.addForme(new Cercle(1,0,4));
            gf.addForme(new Rectangle(1, 0, 0, 10));
            gf.afficheListeFormes();
    }
}

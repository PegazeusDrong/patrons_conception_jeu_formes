package forme;

public class Main {
    public static void main(String[] args) {
            GroupeFormes gf = new GroupeFormes();
            Cercle c1 = new Cercle(8,0,2);
            Cercle c2 = new Cercle(0, 0, 4);
            Rectangle r1 = new Rectangle(2, 2, 1, 3);
            Rectangle r2 = new Rectangle(0, 0, 3, 2);
            gf.addForme(c1);
            gf.addForme(c2);
            gf.addForme(r1);
            gf.addForme(r2);
            
            System.out.println(c1.touch(c2));
            System.out.println(r1.touch(r2));
            System.out.println(c2.touch(r2));
            System.out.println(r2.touch(c2));

            System.err.println("aire c1 : "+ c1.getAire());
            System.err.println("aire c2 : "+ c2.getAire());
            System.err.println("aire r1 : "+ r1.getAire());
            System.err.println("aire r2 : "+ r2.getAire());

            System.err.println("aire totale : "+ gf.getAireTotale());

            gf.afficheListeFormes();
    }
}

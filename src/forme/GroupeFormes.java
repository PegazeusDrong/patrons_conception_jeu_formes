package forme;

import java.util.*;

import mvc.AbstractModeleEcoutable;

public class GroupeFormes extends AbstractModeleEcoutable{
    //En faire 2, un groupe par type.

    private List<Forme> listeFormes;

    public GroupeFormes(){
        this.listeFormes = new ArrayList<Forme>();
    }

    public void addForme(Forme f){
        if(this.isPlacable(f)){
            this.listeFormes.add(f);
        }
    }

    public void delForme(Forme f){
        this.listeFormes.remove(f);
    }

    public Forme delForme(int x, int y){
        Forme f = this.getFormeWithCoor(x, y);
        this.listeFormes.remove(f);
        return f;
    }

    public void afficheListeFormes(){
        for(Forme f : this.listeFormes){
            f.afficheForme();
        }
    }

    public double getAireTotale(){
        double somme = 0;
        for(Forme f :this.listeFormes){
            somme += f.getAire();
        }
        return somme;
    }

    public List<Forme> getFormes(){
        return this.listeFormes;
    }

    public boolean isPlacable(Forme f){
        for (Forme f2 : this.listeFormes){
            if(f.touch(f2)){
                System.out.println("piece impossible a poser !");
                System.out.println("impossible entre : "+ f + " et " + f2);
                return false;
            }
        }
        System.out.println("pièce posée !");
        return true;
    }

    public Forme getFormeWithCoor(int x, int y){
        for(Forme f : this.listeFormes){
            if(f.contient(x, y)){
                return f;
            }
        }
        return null;
    }
    

}

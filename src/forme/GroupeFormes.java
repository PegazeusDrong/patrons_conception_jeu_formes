package forme;

import java.util.*;

public class GroupeFormes {
    //En faire 2, un groupe par type.

    private List<Forme> listeFormes;

    public GroupeFormes(){
        this.listeFormes = new ArrayList<Forme>();
    }

    public void addForme(Forme f){
        this.listeFormes.add(f);
    }

    public void delForme(Forme f){
        this.listeFormes.remove(f);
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

}

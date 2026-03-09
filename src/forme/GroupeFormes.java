package forme;

import java.util.*;

public class GroupeFormes {
    //En faire 2, un groupe par type.

    private Set<Forme> listeFormes;

    public GroupeFormes(){
        this.listeFormes = new HashSet<Forme>();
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
}

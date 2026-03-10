package mvc;

import java.util.*;

public abstract class AbstractModeleEcoutable implements ModeleEcoutable{

    public ArrayList<EcouteurModele> liste;

    public AbstractModeleEcoutable(){
        this.liste = new ArrayList<EcouteurModele>();
    }

    public void ajoutEcouteur(EcouteurModele e){
        this.liste.add(e);
    }

    public void retraitEcouteur(EcouteurModele e){
        if(this.liste.contains(e)){
            this.liste.remove(e);
        }
    }

    protected void fireChangement(){
        for(EcouteurModele e : this.liste){
            e.modeleMisAJour();
        }
    }
}
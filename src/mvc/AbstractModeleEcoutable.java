package mvc;

import java.util.*;
/**
 * AbstractModeleEcoutable
 */
public abstract class AbstractModeleEcoutable implements ModeleEcoutable{

    public ArrayList<EcouteurModele> liste;

    /**
     * Constructeur par defaut de AbstractModeleEcoutable
     */
    public AbstractModeleEcoutable(){
        this.liste = new ArrayList<EcouteurModele>();
    }

    @Override
    public void ajoutEcouteur(EcouteurModele e){
        this.liste.add(e);
    }

    @Override
    public void retraitEcouteur(EcouteurModele e){
        if(this.liste.contains(e)){
            this.liste.remove(e);
        }
    }
    /**
     * Notifie les ecouteurs que le modele a ete mis a jour
     */
    protected void fireChangement(){
        for(EcouteurModele e : this.liste){
            e.modeleMisAJour();
        }
    }
}
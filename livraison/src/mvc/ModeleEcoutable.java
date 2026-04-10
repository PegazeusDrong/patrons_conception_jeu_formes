package mvc;

public interface ModeleEcoutable{
    /**
     * Ajoute un ecouteur e au modele
     * @param e l'ecouteur
    */
    public void ajoutEcouteur(EcouteurModele e);

    /**
     * Enleve un ecouteur e au modele
     * @param e l'ecouteur
    */
    public void retraitEcouteur(EcouteurModele e);
}
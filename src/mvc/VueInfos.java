package mvc;

import javax.swing.JLabel;
import environnement.*;

public class VueInfos extends JLabel implements EcouteurModele{

    private Jeu jeu;

    /**
     * Constructeur de la vue des infos du jeu
     * @param jeu le jeu
     */
    public VueInfos(Jeu jeu){
        this.jeu = jeu;
        this.MAJTexte();
    }

    @Override
    public void modeleMisAJour(){
        this.MAJTexte();
    }
    
    /**
     * Met a jour le texte de la vue 
     */
    private void MAJTexte(){
        boolean fini = jeu.getEstJeuFini();
        if(fini){
            setText("Score final : " + this.jeu.getScore());
        }
        else{
            setText("Rectangles : " + jeu.getNbRectanglesJoueur() + 
            " | Cercles : "+ jeu.getNbCerclesJoueur());
        }
    }
}

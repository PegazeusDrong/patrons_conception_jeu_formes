package mvc;

import javax.swing.JLabel;
import environnement.*;

public class VueInfos extends JLabel implements EcouteurModele{

    private Jeu jeu;

    public VueInfos(Jeu jeu){
        this.jeu = jeu;
        this.MAJTexte();
    }

    public void modeleMisAJour(){
        this.MAJTexte();
    }
    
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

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
        setText("Rectangles : " + jeu.getNbRectanglesJoueur() + 
        " | Cercles : "+ jeu.getNbCerclesJoueur());
    }
}

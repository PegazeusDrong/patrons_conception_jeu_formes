package StrategyPlacement;

import environnement.*;
import forme.*;

public class PreparedStrategyPlacement implements StrategyPlacement{

    public PreparedStrategyPlacement(){}

    public void execute(Jeu jeu){
        int largeur = jeu.getLargeurJeu();
        int hauteur = jeu.getHauteurJeu();

        Rectangle r = new Rectangle(largeur / 4,hauteur / 4,hauteur / 5,largeur / 3);
        jeu.addFormeObstacles(r);

        // Cercle à gauche
        Cercle c1 = new Cercle(largeur / 4,hauteur * 3 / 4,Math.min(largeur, hauteur) / 10);
        jeu.addFormeObstacles(c1);

        // Cercle à droite
        Cercle c2 = new Cercle(largeur * 3 / 4,hauteur * 3 / 4,Math.min(largeur, hauteur) / 12);
        jeu.addFormeObstacles(c2);
    }
    

}

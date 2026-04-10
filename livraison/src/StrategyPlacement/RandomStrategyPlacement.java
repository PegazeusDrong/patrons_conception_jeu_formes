package StrategyPlacement;

import environnement.*;
import forme.*;

public class RandomStrategyPlacement implements StrategyPlacement{



    @Override
    public void execute(Jeu jeu){
        for(int i = 0;i < 2;i++){
            int randomHauteur = (int)(Math.random() * (jeu.getHauteurJeu() / 2));
            int randomLargeur = (int)(Math.random() * (jeu.getLargeurJeu() / 2));
            int randomX = (int)(Math.random() * (jeu.getLargeurJeu() - randomLargeur));
            int randomY = (int)(Math.random() * (jeu.getHauteurJeu() - randomHauteur));
            Rectangle r = new Rectangle(randomX,randomY,randomHauteur,randomLargeur);
            jeu.addFormeObstacles(r);
        }
        for(int j = 0;j < 4;j++){
            int randomRayon = (int)(Math.random() * (Math.min(jeu.getHauteurJeu(),jeu.getLargeurJeu()) / 2));
            int randomX = (int)(Math.random() * (jeu.getLargeurJeu() - randomRayon));
            int randomY = (int)(Math.random() * (jeu.getHauteurJeu() - randomRayon));
            Cercle c = new Cercle(randomX, randomY, randomRayon);
            jeu.addFormeObstacles(c);
        }
    }
}

package StrategyPlacement;

import environnement.*;
import forme.*;

public class PreparedStrategyPlacement implements StrategyPlacement{

    public PreparedStrategyPlacement(){}

    public void execute(Jeu jeu){
        int largeur = jeu.getLargeurJeu();
        int hauteur = jeu.getHauteurJeu();

        int centreX = largeur / 2;
        int centreY = hauteur / 2;

        int rayonVisage = Math.min(largeur, hauteur) / 3;

        // === CONTOUR DU VISAGE (plein de petits cercles) ===
        int nbPoints = 16;
        int rayonPoint = rayonVisage / 10;

        for(int i = 0; i < nbPoints; i++){
            double angle = 2 * Math.PI * i / nbPoints;

            int x = centreX + (int)(rayonVisage * Math.cos(angle));
            int y = centreY + (int)(rayonVisage * Math.sin(angle));

            Cercle point = new Cercle(x, y, rayonPoint);
            jeu.addFormeObstacles(point);
        }

        // === YEUX ===
        int rayonOeil = rayonVisage / 8;

        int offsetX = rayonVisage / 2;
        int offsetY = rayonVisage / 3;

        Cercle oeilGauche = new Cercle(
            centreX - offsetX,
            centreY - offsetY,
            rayonOeil
        );

        Cercle oeilDroit = new Cercle(
            centreX + offsetX,
            centreY - offsetY,
            rayonOeil
        );

        jeu.addFormeObstacles(oeilGauche);
        jeu.addFormeObstacles(oeilDroit);

        // === BOUCHE (arc avec petits cercles) ===
        int nbPointsBouche = 8;
        int rayonBouche = rayonVisage / 2;
        int rayonPointBouche = rayonVisage / 12;

        for(int i = 0; i < nbPointsBouche; i++){
            double angle = Math.PI * i / (nbPointsBouche - 1); // demi-cercle

            int x = centreX + (int)(rayonBouche * Math.cos(angle));
            int y = centreY + (int)(rayonBouche * Math.sin(angle)) + rayonVisage / 4;

            Cercle c = new Cercle(x, y, rayonPointBouche);
            jeu.addFormeObstacles(c);
        }
    }
    

}

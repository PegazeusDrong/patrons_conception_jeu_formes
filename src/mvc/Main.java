package mvc;

import environnement.Jeu;

public class Main {
    public static void main(String[] args) {
        Jeu jeu = new Jeu();
        jeu.placerCercleJoueur(0, 0, 3);
        jeu.placerRectangleJoueur(10, 10, 5, 10);
        JeuGUI jdg = new JeuGUI(jeu);
    }
}

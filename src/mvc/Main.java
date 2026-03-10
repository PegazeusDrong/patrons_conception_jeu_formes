package mvc;

import environnement.Jeu;

public class Main {
    public static void main(String[] args) {
        Jeu jeu = new Jeu(500,500);
        JeuGUI jdg = new JeuGUI(jeu);
    }
}

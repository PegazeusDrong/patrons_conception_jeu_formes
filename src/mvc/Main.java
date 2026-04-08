package mvc;

import environnement.Jeu;
import StrategyPlacement.*;

public class Main {
    public static void main(String[] args) {
        StrategyPlacement strat = new FileStrategyPlacement("src/data/formes.txt");
        Jeu jeu = new Jeu(strat);
        JeuGUI jdg = new JeuGUI(jeu);
    }
}

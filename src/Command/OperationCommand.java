package Command;

import environnement.Jeu;

public interface OperationCommand {
    /**
     * Effectue la commande sur le jeu jeu
     * @param jeu le jeu
     */
    void operate(Jeu jeu);
    /**
     * Annule la commande sur le jeu jeu
     * @param jeu le jeu
     */
    void compensate(Jeu jeu);
}

package Command;

import environnement.Jeu;

public interface OperationCommand {
    void operate(Jeu jeu);
    void compensate(Jeu jeu);
}

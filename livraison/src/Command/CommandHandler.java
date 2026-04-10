package Command;

import java.util.Stack;

import environnement.Jeu;

public class CommandHandler {

    private Stack<OperationCommand> stackUndo = new Stack<OperationCommand>();
    private Stack<OperationCommand> stackRedo = new Stack<OperationCommand>();

    /**
     * Execute la commande c sur le jeu jeu
     * @param c la commande c
     * @param jeu le jeu jeu
     */
    public void execute(OperationCommand c, Jeu jeu) {
        c.operate(jeu);
        stackUndo.push(c);
        stackRedo.clear();
        System.out.println("Commande effectuée");
    }

    /**
     * Annule la derniere commande effectuee sur le jeu jeu
     * @param jeu le jeu**2
     */
    public void undo (Jeu jeu) {
        if (stackUndo.isEmpty()) return;
        OperationCommand c = stackUndo.pop();
        c.compensate(jeu);
        stackRedo.push(c);
    }

    /**
     * Annule l'annulation la derniere commande annulée sur le jeu jeu
     * @param jeu le jeu**2
     */
    public void redo (Jeu jeu) {
        if (stackRedo.isEmpty()) return;
        OperationCommand c = stackRedo.pop();
        c.operate(jeu);
        stackUndo.push(c);
    }

}

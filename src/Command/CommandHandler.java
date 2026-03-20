package Command;

import java.util.Stack;

import environnement.Jeu;

public class CommandHandler {

    private Stack<OperationCommand> stackUndo = new Stack<OperationCommand>();
    private Stack<OperationCommand> stackRedo = new Stack<OperationCommand>();

    public void execute(OperationCommand c, Jeu jeu) {
        c.operate(jeu);
        stackUndo.push(c);
        stackRedo.clear();
        System.out.println("Commande effectuée");
    }


    public void undo (Jeu jeu) {
        if (stackUndo.isEmpty()) return;
        OperationCommand c = stackUndo.pop();
        c.compensate(jeu);
        stackRedo.push(c);
    }

    public void redo (Jeu jeu) {
        if (stackRedo.isEmpty()) return;
        OperationCommand c = stackRedo.pop();
        c.operate(jeu);
        stackUndo.push(c);
    }

}

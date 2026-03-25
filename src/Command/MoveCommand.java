package Command;

import environnement.Jeu;
import forme.Forme;

public class MoveCommand implements OperationCommand {
    private int x_previous;
    private int y_previous;
    private int x_act;
    private int y_act;
    private Forme f;
    public MoveCommand(int x_act, int y_act, int x_previous, int y_previous, Forme f){
        this.x_act = x_act;
        this.y_act = y_act;
        this.x_previous = x_previous;
        this.y_previous = y_previous;
        this.f = f;
    }

    @Override
    public void operate(Jeu jeu) {
        this.f.setCoord(this.x_act, this.y_act);
    }


    @Override
    public void compensate(Jeu jeu) {
        this.f.setCoord(this.x_previous, this.y_previous);
    }
    
}

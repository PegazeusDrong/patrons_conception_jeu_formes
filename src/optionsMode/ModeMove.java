package optionsMode;

import java.awt.Graphics;
import java.awt.event.MouseEvent;

import Command.CommandHandler;
import Command.MoveCommand;
import environnement.Jeu;
import forme.Forme;

public class ModeMove implements Mode {
    private Jeu jeu;
    private int x_previous;
    private int y_previous;
    private Forme f;

    public ModeMove(Jeu jeu) {
        this.jeu = jeu;
    }

    @Override
    public void actionPressed(MouseEvent e, CommandHandler handler) {
        this.x_previous = e.getX();
        this.y_previous = e.getY();
        this.f = this.jeu.getFormeJoueur(x_previous, y_previous);   
    }

    @Override
    public void actionReleased(MouseEvent e, CommandHandler handler) {
        handler.execute(new MoveCommand(e.getX(), e.getY(), this.x_previous, this.y_previous, this.f), jeu);
        this.jeu.setDraggedNull();

    }

    @Override
    public void actionDragged(MouseEvent e, CommandHandler handler) {
        this.f.setCoord(e.getX(), e.getY());
    }

    @Override
    public void paint(Graphics g) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'paint'");
    }


}

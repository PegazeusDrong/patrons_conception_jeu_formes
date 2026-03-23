package optionsMode;

import java.awt.Graphics;
import java.awt.event.MouseEvent;

import Command.CercleCreateCommand;
import Command.CommandHandler;
import Command.SuppCommand;
import environnement.Jeu;

public class ModeSupp implements Mode{

    private Jeu jeu;
    
    public ModeSupp(Jeu jeu) {
        this.jeu = jeu;
    }
    @Override
    public void actionPressed(MouseEvent e, CommandHandler handler) {
        int x = e.getX();
        int y = e.getY();
        this.jeu.setDraggedNull();
        handler.execute(new SuppCommand(this.jeu.getFormeJoueur(x, y)), jeu);
    }

    @Override
    public void actionReleased(MouseEvent e, CommandHandler handler) {
        return;
    }

    @Override
    public void actionDragged(MouseEvent e, CommandHandler handler) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'actionDragged'");
    }

    @Override
    public void paint(Graphics g) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'paint'");
    }
    
}

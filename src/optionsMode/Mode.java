package optionsMode;

import java.awt.Graphics;
import java.awt.event.MouseEvent;

import Command.CommandHandler;
import environnement.Jeu;

public interface Mode {
    void actionPressed(MouseEvent e, CommandHandler handler);
    void actionReleased(MouseEvent e, CommandHandler handler);
    void actionDragged(MouseEvent e, CommandHandler handler);
    void paint(Graphics g); // Affichage de la forme durant la creation
}

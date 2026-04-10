package optionsMode;

import java.awt.Graphics;
import java.awt.event.MouseEvent;

import Command.CommandHandler;

public interface Mode {
    /**
     * Defini l'action a effectuer lorsqu'on appuie sur la souris
     * @param e le mouse event
     * @param handler le gestionnaire de commande
     */
    void actionPressed(MouseEvent e, CommandHandler handler);
    /**
     * Defini l'action a effectuer lorsqu'on relache la souris
     * @param e le mouse event
     * @param handler le gestionnaire de commande
     */
    void actionReleased(MouseEvent e, CommandHandler handler);
    /**
     * Defini l'action a effectuer lorsqu'on fait glisser la souris
     * @param e le mouse event
     * @param handler le gestionnaire de commande
     */
    void actionDragged(MouseEvent e, CommandHandler handler);
    /**
     * Affiche de la forme durant la creation
     * @param g g
     */
    void paint(Graphics g);
}

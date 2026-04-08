package optionsMode;

import java.awt.event.MouseEvent;

import Command.CommandHandler;

public abstract class ModePlacement implements Mode{
    @Override
    public void actionDragged(MouseEvent e, CommandHandler handler) {
        System.out.println("Drag n'est pas encore disponible dans ce mode");
    }
}

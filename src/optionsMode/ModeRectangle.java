package optionsMode;

import java.awt.Graphics;
import java.awt.event.MouseEvent;

import Command.CommandHandler;
import Command.RectCreateCommand;
import environnement.Jeu;
import mvc.VueJeu;

public class ModeRectangle extends ModePlacement {

    private Jeu jeu;

    private int xDepart;
    private int yDepart;

    private int xCourant;
    private int yCourant;
    private boolean placement = false;

    public ModeRectangle(Jeu jeu) {
        this.jeu = jeu;
    }
    @Override
    public void actionPressed(MouseEvent e, CommandHandler handler) {
        xDepart = e.getX();
        yDepart = e.getY();
        xCourant = xDepart;
        yCourant = yDepart;
        placement = true;
    }

    @Override
    public void actionReleased(MouseEvent e, CommandHandler handler) {
        placement = false;
        int xFin = e.getX();
        int yFin = e.getY();

        int largeur = Math.abs(xFin - xDepart);
        int hauteur = Math.abs(yFin - yDepart);

        int x;
        int y;
        x = Math.min(xDepart,xFin);
        y = Math.min(yDepart, yFin);
        this.jeu.setDraggedNull();
        handler.execute(new RectCreateCommand(x, y, hauteur, largeur), jeu);

        
    }

    @Override
    public void actionDragged(MouseEvent e, CommandHandler handler){
        if(placement){
            int xFin = e.getX();
            int yFin = e.getY();

            int largeur = Math.abs(xFin - xDepart);
            int hauteur = Math.abs(yFin - yDepart);

            int x;
            int y;
            x = Math.min(xDepart,xFin);
            y = Math.min(yDepart, yFin);
            this.jeu.setDraggedRect(x, y, hauteur, largeur);
        }
    }

    @Override
    public void paint(Graphics g) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'paint'");
    }
    
}

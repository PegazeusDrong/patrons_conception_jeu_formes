package optionsMode;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.MouseEvent;

import Command.CommandHandler;
import Command.RectCreateCommand;
import environnement.Jeu;
import forme.Rectangle;
import forme.Forme;

public class ModeRectangle extends ModePlacement {

    private Jeu jeu;

    private int xDepart;
    private int yDepart;

    private int xCourant;
    private int yCourant;
    private boolean placement = false;

    /**
     * Constructeur du mode rectangle sur le jeu jeu
     * @param jeu le jeu
     */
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
        if (jeu.isPlacable((Forme) new Rectangle(x, y, hauteur, largeur))){
            handler.execute(new RectCreateCommand(x, y, hauteur, largeur), jeu);
            System.out.println("Cercle ajoute au handler");
        }

        
    }

    @Override
    public void actionDragged(MouseEvent e, CommandHandler handler){
            this.xCourant = e.getX();
            this.yCourant = e.getY();
    }

    @Override
    public void paint(Graphics g) {
        if(placement){
            int x;
            int y;
            System.out.println("oui");
            g.setColor(Color.LIGHT_GRAY);
            int largeur = Math.abs(this.xCourant - this.xDepart);
            int hauteur = Math.abs(this.yCourant- this.yDepart);
            x = Math.min(this.xDepart,this.xCourant);
            y = Math.min(this.yDepart, this.yCourant);

            g.fillRect(x, y, largeur, hauteur);

        }

    }
    
}

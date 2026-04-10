package optionsMode;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.MouseEvent;

import Command.CercleCreateCommand;
import Command.CommandHandler;
import environnement.Jeu;
import forme.Cercle;
import forme.Forme;

public class ModeCercle extends ModePlacement{

    private Jeu jeu;

    private int xDepart;
    private int yDepart;

    private int xCourant;
    private int yCourant;
    private boolean placement = false;

    /**
     * Constructeur du mode Cercle sur le jeu 
     * @param jeu le jeu
     */
    public ModeCercle(Jeu jeu) {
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

        int rayon = (int)Math.sqrt(Math.pow(xFin - xDepart,2) + Math.pow(yFin - yDepart,2));
        this.jeu.setDraggedNull();
        if (jeu.isPlacable((Forme) new Cercle(xDepart, yDepart, rayon))){
            handler.execute(new CercleCreateCommand(xDepart, yDepart, rayon), jeu);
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
            g.setColor(Color.LIGHT_GRAY);
            int rayon = (int)Math.sqrt(Math.pow(this.xCourant - xDepart,2) + Math.pow(this.yCourant - yDepart,2));
            g.fillOval(this.xDepart - rayon, this.yDepart - rayon, 2*rayon, 2*rayon);
        }
        
    }
}

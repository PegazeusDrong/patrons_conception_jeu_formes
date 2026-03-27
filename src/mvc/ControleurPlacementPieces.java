package mvc;

import java.awt.event.*;
import environnement.Jeu;
import forme.*;
import optionsMode.Mode;
import optionsMode.ModePlacement;
import optionsMode.ModeRectangle;
import Command.*;

public class ControleurPlacementPieces extends MouseAdapter implements MouseMotionListener {

    private Mode mode; // remplacer ce truc par des STATES

    private Jeu jeu;
    private VueJeu vue;

    private int xDepart;
    private int yDepart;

    private int xCourant;
    private int yCourant;
    private boolean placement = false;

    private CommandHandler handler = new CommandHandler();

    public ControleurPlacementPieces(Jeu jeu,VueJeu vue){
        this.jeu = jeu;
        this.mode = new ModeRectangle(jeu);
        this.vue = vue;
    }

    public void setMode(Mode mode){
        this.mode = mode;
    }

    public Mode getMode(){
        return this.mode;
    }

    @Override
    public void mousePressed(MouseEvent e){
        mode.actionPressed(e, handler);
        vue.repaint();
    }

    @Override 
    public void mouseReleased(MouseEvent e){

        mode.actionReleased(e, handler);
        vue.repaint();
    }

    @Override
    public void mouseDragged(MouseEvent e){
        mode.actionDragged(e,handler);
        vue.repaint();
    }

    public void RedoAction(){
        this.handler.redo(this.jeu);
        this.jeu.fireChangement();
    }

    public void UndoAction(){
        this.handler.undo(this.jeu);
        this.jeu.fireChangement();
    }

}

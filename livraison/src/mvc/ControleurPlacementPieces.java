package mvc;

import java.awt.event.*;
import environnement.Jeu;
import forme.*;
import optionsMode.Mode;
import optionsMode.ModePlacement;
import optionsMode.ModeRectangle;
import Command.*;

public class ControleurPlacementPieces extends MouseAdapter implements MouseMotionListener {

    private Mode mode;

    private Jeu jeu;
    private VueJeu vue;

    private int xDepart;
    private int yDepart;

    private int xCourant;
    private int yCourant;
    private boolean placement = false;

    private CommandHandler handler = new CommandHandler();

    /**
     * Constructeur de ControleurPlacementPieces
     * @param jeu le jeu
     * @param vue la vue
     */
    public ControleurPlacementPieces(Jeu jeu,VueJeu vue){
        this.jeu = jeu;
        this.mode = new ModeRectangle(jeu);
        this.vue = vue;
    }

    /**
     * Defini le mode
     * @param mode Le mode
     */
    public void setMode(Mode mode){
        this.mode = mode;
    }

    /**
     * Renvoie le mode
     * @return Le mode
     */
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

    /**
     * Annule l'action precedente (enregistrer dans le handler) et actualise la vue
     */
    public void RedoAction(){
        this.handler.redo(this.jeu);
        this.jeu.fireChangement();
    }

    /**
     * Annule l'annulation (desannule en gros) de l'action et actualise la vue
     */
    public void UndoAction(){
        this.handler.undo(this.jeu);
        this.jeu.fireChangement();
    }

}

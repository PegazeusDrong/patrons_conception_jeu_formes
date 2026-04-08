package mvc;

import javax.swing.*;

import Command.CommandHandler;

import java.awt.*;
import java.awt.event.*;
import java.awt.event.ActionEvent.*;

import environnement.*;
import optionsMode.Mode;
import optionsMode.ModeCercle;
import optionsMode.ModeMove;
import optionsMode.ModeRectangle;
import optionsMode.ModeSupp;

public class JeuGUI extends JFrame implements ActionListener{


    public Jeu jeu;
    public VueJeu vue;
    public VueInfos vueInfos;
    public JButton suivant;

    private int h_DIM;
    private int l_DIM;


    private JButton RectangleBouton;
    private JButton CercleBouton;
    private ControleurPlacementPieces controleur;
    
    /**
     * Constructeur de la fenêtre de jeu
     * @param jeu le jeu
     */
    public JeuGUI(Jeu jeu){
        super();
        this.jeu = jeu;
        this.init();
        
    }

    /**
     * Constructeur de la fenêtre de jeu avec un jeu par defaut
     */
    public JeuGUI(){
        super();
        this.jeu = new Jeu();
        this.init();
    }

    /**
     * Initialise le jeu
     */
    private void init(){
        this.h_DIM = this.jeu.getHauteurJeu();
        this.l_DIM = this.jeu.getLargeurJeu();

        // Vues et coordinations avec le jeu
        this.vue = new VueJeu(this.jeu);
        this.vueInfos = new VueInfos(this.jeu);
        this.jeu.ajoutEcouteur(this.vue);
        this.jeu.ajoutEcouteur(this.vueInfos);


        ControleurPlacementPieces controleur = new ControleurPlacementPieces(this.jeu,this.vue);
        this.vue.addMouseListener(controleur);
        this.vue.addMouseMotionListener(controleur);
        this.vue.setController(controleur);

        JButton RectangleBouton = new JButton("███");
        JButton CercleBouton = new JButton("⬤");

        JButton RedoBouton = new JButton("↻");
        JButton UndoBouton = new JButton("↺");

        JButton SuppButton = new JButton("🗑");
        JButton DragButton = new JButton("🖰");
        RectangleBouton.addActionListener(e->controleur.setMode(new ModeRectangle(jeu)));
        CercleBouton.addActionListener(e->controleur.setMode(new ModeCercle(jeu)));
        RedoBouton.addActionListener(e->controleur.RedoAction());
        UndoBouton.addActionListener(e->controleur.UndoAction());
        SuppButton.addActionListener(e->controleur.setMode(new ModeSupp(jeu)));
        DragButton.addActionListener(e->controleur.setMode(new ModeMove(jeu)));

        JPanel boutonsPanel = new JPanel();
        boutonsPanel.add(RectangleBouton);
        boutonsPanel.add(CercleBouton);
        boutonsPanel.add(SuppButton);
        boutonsPanel.add(this.vueInfos);
        boutonsPanel.add(UndoBouton);
        boutonsPanel.add(DragButton);
        boutonsPanel.add(RedoBouton);
        this.add(boutonsPanel,BorderLayout.NORTH);

        this.add(this.vue, BorderLayout.CENTER);
        this.setSize(this.h_DIM, this.l_DIM);
        this.setLocation(500, 300);
        this.setVisible(true);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    @Override
    public void actionPerformed(ActionEvent e){
        return;
    }

}
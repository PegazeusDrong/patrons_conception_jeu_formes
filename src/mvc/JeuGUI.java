package mvc;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.event.ActionEvent.*;

import environnement.*;

public class JeuGUI extends JFrame implements ActionListener{

    public Jeu jeu;
    public VueJeu vue;
    public JButton suivant;
    
    public JeuGUI(Jeu jeu){
        super();
        this.jeu = jeu;
        this.vue = new VueJeu(this.jeu);
        this.jeu.ajoutEcouteur(this.vue);
        this.add(this.vue, BorderLayout.CENTER);
        this.setSize(500, 500);
        this.setLocation(500, 300);
        this.setVisible(true);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public JeuGUI(){
        super();
        this.jeu = new Jeu();
        this.vue = new VueJeu(this.jeu);
        this.jeu.ajoutEcouteur(this.vue);
        this.add(this.vue, BorderLayout.CENTER);
        this.setSize(500, 500);
        this.setLocation(500, 300);
        this.setVisible(true);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    @Override
    public void actionPerformed(ActionEvent e){

    }

}
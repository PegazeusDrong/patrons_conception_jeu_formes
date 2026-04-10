package StrategyPlacement;

import environnement.Jeu;
import forme.*;

import java.io.*;
import java.util.*;

public class FileStrategyPlacement implements StrategyPlacement{

    private List<Forme> current = new ArrayList<>();

    /**
     * Constructeur 
     * @param filename le chemin vers le fichier 
     */
    public FileStrategyPlacement(String filename){
        chargerFichier(filename);
    }

    /**
     * Charge un fichier de formes
     * @param filename le chemin vers le fichier
     */
    private void chargerFichier(String filename){
        
        try(BufferedReader br = new BufferedReader(new FileReader(filename))){
            String line;

            while((line = br.readLine()) != null){
                // une ligne équivaut a une forme
                line = line.trim();


                String[] tokens = line.split(" ");

                /// on identifie les formes de la partie
                if(tokens[0].equals("RECT")){
                    int x = Integer.parseInt(tokens[1]);
                    int y = Integer.parseInt(tokens[2]);
                    int h = Integer.parseInt(tokens[3]);
                    int l = Integer.parseInt(tokens[4]);
                    current.add(new Rectangle(x, y, h, l));
                }
                else if(tokens[0].equals("CIRCLE")){
                    int x = Integer.parseInt(tokens[1]);
                    int y = Integer.parseInt(tokens[2]);
                    int r = Integer.parseInt(tokens[3]);
                    current.add(new Cercle(x, y, r));
                }
            }

        } catch(Exception e){
            e.printStackTrace();
        }
    }

    @Override
    public void execute(Jeu jeu){
        for (Forme f : current){
            jeu.addFormeObstacles(f);
        }
    }
}
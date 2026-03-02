/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tppoojeu;

import javax.swing.JFrame ;
/**
 *
 * @author axel
 */
public class TpPooJeu {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) 
    {
        JFrame frame = new JFrame() ;
        frame.setSize( 600, 600 );
        frame.setVisible( true ) ;
        
        TerrainDeJeu terrain = new TerrainDeJeu() ;
        frame.add( terrain ) ;
        
    }
    
}

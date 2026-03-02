/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tppoojeu;

import javax.swing.JPanel;
import java.awt.Graphics ;

/**
 *
 * @author axel
 */
public class TerrainDeJeu extends JPanel 
{
    public TerrainDeJeu()
    {
        super() ; // Appel du constructeur de la classe mère JPanel
    }
    
    @Override
    public void paintComponent( Graphics stylo )
    {
        stylo.drawLine( 10, 10, 200, 300 );
    }
    
}

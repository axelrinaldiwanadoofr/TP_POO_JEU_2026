/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tppoojeu;

import javax.swing.JPanel;
import java.awt.Graphics ;
import java.awt.image.BufferedImage ;
import java.awt.Graphics2D ;
import java.awt.image.ImageObserver ;
import java.io.File ;
import java.io.IOException ;
import javax.imageio.ImageIO ;

/**
 *
 * @author axel
 */
public class TerrainDeJeu extends JPanel 
{
    public TerrainDeJeu()
    {
        super() ; // Appel du constructeur de la classe mère JPanel
        
        // Charge une image de mur
        this.mur = TerrainDeJeu.loadImage( "/home/axel/NetBeansProjects/TpPooJeu/images/mur.bmp" ) ;
    }
    
    @Override
    public void paintComponent( Graphics stylo )
    {
        stylo.drawLine( 10, 10, 200, 300 );
        stylo.drawImage(mur, 100, 100, this) ;
        stylo.drawImage(mur, 150, 100, this) ;
    }
    
    static public BufferedImage loadImage( String filePath )
    {
        File fImage = new File( filePath ) ;
        
        try
        {
            return ImageIO.read(fImage) ;
        }
        catch( IOException error )
        {
            System.out.println( "L'image ne pas être chargée " + error.getMessage() + " : " + fImage.getPath() ) ;
            return null ;
        }
    }
    
    private BufferedImage mur ;
        
}

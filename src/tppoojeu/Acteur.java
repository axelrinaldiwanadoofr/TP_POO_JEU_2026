/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tppoojeu;

/**
 *
 * @author axel
 */
public class Acteur 
{
    public Acteur( float x, float y)
    {
        this.x = x ;
        this.y = y ;
        this.width = 32.0f ;
        this.height = 32.0f ;
    }
    
    public float getWidth()
    {
        return this.width ;
    }
    
    public void setWidth( float valeur )
    {
        if( valeur >= 0.0f )
        {
            this.width = valeur ;
        }
    }
    
    public float x ;
    public float y ;
    private float width ;
    private float height ;
}

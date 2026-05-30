import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Michael Steven Taborda Ceron
 * David Marin
 * Juego Ping Pong Modificado
 */
public class Jugador2 extends Actor
{
    public static final int UP=0;
    public static final int DOWN=1;
    public void Jugador2()
    {
        // Add your action code here.
    }
    public void act()
    {
        if (Greenfoot.isKeyDown("up")){
            setDireccion(UP);
        }
        if (Greenfoot.isKeyDown("down")){
            setDireccion(DOWN);
        }
    }
    public void setDireccion(int direccion){
        switch(direccion){
            case UP:
            setRotation(270);
            if(Greenfoot.isKeyDown("space")){
            setLocation(getX(),getY()-10); 
        }
        else{
            setLocation(getX(),getY()-1);
        }
            break;
            case DOWN:
            setRotation(90);
            if(Greenfoot.isKeyDown("space")){
            setLocation(getX(),getY()+10); 
        }
        else{
            setLocation(getX(),getY()+1);
        }
            break;
        }
    }
}

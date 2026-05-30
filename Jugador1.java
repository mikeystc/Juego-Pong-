import greenfoot.*;  

/**
 * Michael Steven Taborda Ceron
 * David Marin
 * Juego Ping Pong Modificado
 */
public class Jugador1 extends Actor
{
    public static final int W=0;
    public static final int S=1;
    public void Jugador1()
    {
        // Add your action code here.
    }
    public void act()
    {
        if (Greenfoot.isKeyDown("w")){
            setDireccion(W);
        }
        if (Greenfoot.isKeyDown("s")){
            setDireccion(S);
        }
    }
    public void setDireccion(int direccion){
        switch(direccion){
            case W:
            setRotation(270);
            if(Greenfoot.isKeyDown("g")){
            setLocation(getX(),getY()-10); 
        }
        else{
            setLocation(getX(),getY()-1);
        }
            break;
            case S:
            setRotation(90);
            if(Greenfoot.isKeyDown("g")){
            setLocation(getX(),getY()+10); 
        }
        else{
            setLocation(getX(),getY()+1);
        }
            break;
        }
    }
}
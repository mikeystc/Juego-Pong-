import greenfoot.*;  

/**
 * Michael Steven Taborda Ceron
 * David Marin
 * Juego Ping Pong Modificado
 */
public class lifes extends Actor
{
    int c=1;
    public lifes(){
        
    }
    public void Disminuir(){
        c--;
        if(c==0)
    {
        setImage(new GreenfootImage("GAME OVER", 50, Color.WHITE, new Color(0,0,0,0)));
        Greenfoot.stop();
    }
    }
}


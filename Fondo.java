import greenfoot.*;

/**
 * Michael Steven Taborda Ceron
 * David Marin
 * Juego Ping Pong Modificado
 */
public class Fondo extends World
{
    public lifes objLife;
    public Fondo()
    {    
        super(600, 400, 1); 
        Jugador1 j1=new Jugador1 ();
        addObject (j1, 60, 225);
        
        Jugador2 j2=new Jugador2 ();
        addObject (j2, 535, 225);
        
        crearPelota(1);
        objLife=new lifes();
    }
    
    public void crearPelota(int numero){
        for (int i=0;i<numero;i++){
            Pelota p=new Pelota();
            int x=Greenfoot.getRandomNumber(getWidth());
            int y=Greenfoot.getRandomNumber(getHeight());
            addObject(p,x,y);
        }
    }
}

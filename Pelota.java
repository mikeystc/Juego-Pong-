import greenfoot.*; 

/**
 * Michael Steven Taborda Ceron
 * David Marin
 * Juego Ping Pong Modificado
 */
public class Pelota extends Actor
{
    public void act()
    {
        move(2);
        World m=getWorld();
        if(getX()>=m.getWidth()-5||getX()<=5){
            turn(180);
            if(Greenfoot.getRandomNumber(100)<90){
            turn(Greenfoot.getRandomNumber(90-45));
        }
        }
        if(getY()>=m.getHeight()-5||getY()<=5){
            turn(180);
            if(Greenfoot.getRandomNumber(100)<90){
            turn(Greenfoot.getRandomNumber(90-45));
        }
        }
        Actor Jugador1=getOneObjectAtOffset(0,0,Jugador1.class);
        if(Jugador1!=null){
            setImage(new GreenfootImage("GAME OVER", 50, Color.WHITE, new Color(0,0,0,0)));
            Greenfoot.stop();
            Fondo f=(Fondo)getWorld();
            getWorld().removeObject(Jugador1);
            f.objLife.Disminuir();
            getWorld().addObject(new Jugador1(),50,300);
        }
        Actor Jugador2=getOneObjectAtOffset(0,0,Jugador2.class);
        if(Jugador2!=null){
            setImage(new GreenfootImage("GAME OVER", 50, Color.WHITE, new Color(0,0,0,0)));
            Greenfoot.stop();
            Fondo f=(Fondo)getWorld();
            getWorld().removeObject(Jugador2);
            f.objLife.Disminuir();
            getWorld().addObject(new Jugador2(),50,300);
        }
    }
}

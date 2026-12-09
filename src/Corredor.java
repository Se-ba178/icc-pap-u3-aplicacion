import java.awt.*;
import java.util.concurrent.ThreadLocalRandom;


public class Corredor {
    final String nombre;
    final Color color;
    int x;

    public Corredor(String nombre, int x , Color color) {
        this.nombre = nombre;
        this.x = x;
        this.color = color;
    }
    public int paso(){
        return ThreadLocalRandom.current().nextInt(3,12);

    }
    public int pausa(){
        return ThreadLocalRandom.current().nextInt(60,160);
        
    }

    //En lugar de implementar la interfaz Clonable 
    //Metodo es nuestro patron prototype para clonar mi corredor con un metodo explicito 
    public Corredor copiar(String name ){
        return  new Corredor(name, this.x, this.color);

    } 
    



    

    
}

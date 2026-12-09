import java.awt.*;
import java.util.concurrent.ThreadLocalRandom;

public class Corredor {
    final String nombre;
    final Color color;
    int x;

    private final Velocidad normal = new VelocidadNormal();
    private  Velocidad velocidad = normal;

    public Corredor(String nombre, int x, Color color) {
        this.nombre = nombre;
        this.x = x;
        this.color = color;
    }

    public int paso() {
        return ThreadLocalRandom.current().nextInt(3, 12);

    }

    public long pausa() {
        return velocidad.pausa();

    }

    // En lugar de implementar la interfaz Clonable
    // Metodo es nuestro patron prototype para clonar mi corredor con un metodo
    // explicito

    public Corredor copiar(String name) {
        return new Corredor(name, this.x, this.color);

    }

    public void acelerar(boolean activo) {
        velocidad = activo ? new VelocidadRapida(normal) : normal;
    }
}

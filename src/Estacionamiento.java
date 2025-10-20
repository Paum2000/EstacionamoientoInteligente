import java.util.ArrayList;
import java.util.concurrent.Semaphore;

public class Estacionamiento {
    private final int capacidadMaxima = 5;
    private final Semaphore semaphore = new Semaphore(capacidadMaxima);
    private final ArrayList<Coche> cochesAparcados = new ArrayList<>();
}

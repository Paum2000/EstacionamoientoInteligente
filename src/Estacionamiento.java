import java.util.ArrayList;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicInteger;

public class Estacionamiento {
    private final int capacidadMaxima = 5;
    private final Semaphore semaforo = new Semaphore(capacidadMaxima);
    private final ArrayList<Coche> cochesAparcados = new ArrayList<>();
    private AtomicInteger aparcados = new AtomicInteger(0);
    

    public void incrementar() {
        aparcados.incrementAndGet();
    }

    public int obtenerValor() {
        return aparcados.get();
    }


    public boolean entrar(Coche coche) {
        boolean aparcado = false;

        try {

            // Coche normal: espera hasta 5 segundos por una plaza
            if (semaforo.tryAcquire(5, java.util.concurrent.TimeUnit.SECONDS)) {
                synchronized (cochesAparcados) {
                    cochesAparcados.add(coche);
                    aparcado = true;
                    incrementar();
                    System.out.println(coche.getNombre() + " ha aparcado.");
                }
            }else if(coche.esVip()){
                synchronized (cochesAparcados) {
                    if (cochesAparcados.size() == capacidadMaxima) {
                        // Si está lleno, expulsa un coche no VIP
                        desalojarCoche(coche);
                        aparcado = true;
                        incrementar();
                    }
                }
            }


        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        return aparcado;
    }

    public void salir(Coche coche) {
        synchronized (cochesAparcados) {
            if (cochesAparcados.remove(coche)) {
                semaforo.release(); // libera la plaza
                System.out.println(coche.getNombre() + " ha salido del estacionamiento.");
            } else {
                System.out.println(coche.getNombre() + " no se encontraba en el estacionamiento.");
            }
        }
    }

    private void desalojarCoche(Coche cocheVIP) throws InterruptedException {
        boolean desalojar = false;
        synchronized (cochesAparcados) {
            int i = 0;
            while (!desalojar) {
                if (!cochesAparcados.get(i).esVip()) {
                    salir(cochesAparcados.get(i));
                    desalojar = true;
                    System.out.println(cochesAparcados.get(i).toString() + " ha salido desalojado del estacionamiento.");
                }
                i++;
            }
            semaforo.acquire();
            cochesAparcados.add(cocheVIP);
            System.out.println(cocheVIP.getNombre() + " (VIP) ha aparcado.");
        }
    }

    public void iniciarMonitor() {
        Thread monitor = new Thread(() -> {
            try {
                Thread.sleep(1000);
                while (cochesAparcados.size() != 0) {
                    System.out.println("=== Estado del Estacionamiento ===\nAutos actuales: " + cochesAparcados.size()+"\nEspacios disponibles: " + (capacidadMaxima-cochesAparcados.size() )+"\n----------------------------------");
                    Thread.sleep(1000);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });
        monitor.start();
    }
}

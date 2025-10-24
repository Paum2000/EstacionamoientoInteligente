public class Coche extends Thread{
    private String nombre;
    private boolean vip;
    private final Estacionamiento estacionamiento;

    public Coche(String nombre,boolean vip, Estacionamiento estacionamiento) {
        this.nombre = nombre;
        this.vip = vip;
        this.estacionamiento = estacionamiento;
    }

    public String getNombre() {
        return nombre;
    }

    public boolean esVip() {
        return vip;
    }

    public Estacionamiento getEstacionamiento() {
        return estacionamiento;
    }
     @Override
    public void run() {
         try {
             // Intentar entrar al estacionamiento
             if (estacionamiento.entrar(this)) {
                 System.out.println(toString() + " ha entrado al estacionamiento.");

                 // Simular tiempo estacionado entre 2 y 6 segundos
                 int tiempoEstacionado = (int) (2000 + Math.random() * 4000);
                 Thread.sleep(tiempoEstacionado);

                 // Salir del estacionamiento
                 estacionamiento.salir(this);
             } else {
                 System.out.println(toString() + " no pudo entrar, estacionamiento lleno.");
             }
         } catch (InterruptedException e) {
             System.err.println(toString() + " fue interrumpido.");
             Thread.currentThread().interrupt();
         }
     }

    @Override
    public String toString() {
        if (vip) {
            return "[VIP] " + nombre;
        } else {
            return "[Normal] " + nombre;
        }
    }
}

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

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public boolean esVip() {
        return vip;
    }

    public void setVip(boolean vip) {
        this.vip = vip;
    }
    public Estacionamiento getEstacionamiento() {
        return estacionamiento;
    }
     @Override
    public void run() {}

    @Override
    public String toString() {
        if (vip) {
            return "[VIP] " + nombre;
        } else {
            return "[Normal] " + nombre;
        }
    }
}

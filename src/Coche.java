public class Coche extends Thread{
    private String nombre;
    private boolean vip;
    private final Estacionamiento estacionamiento;

    public Coche(String nombre,boolean vip, Estacionamiento estacionamiento) {
        this.nombre = nombre;
        this.vip = vip;
        this.estacionamiento = estacionamiento;
    }
}

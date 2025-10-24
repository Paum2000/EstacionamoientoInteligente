import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Estacionamiento estacionamiento = new Estacionamiento();
        List<Coche> coches = new ArrayList<>();

        int totalCoches = 15;
        int maxVip = totalCoches / 3;
        int vipCount = 0;

        estacionamiento.iniciarMonitor();

        // Crear los coches (1/3 VIP)
        for (int i = 1; i <= totalCoches; i++) {
            boolean vip;
            if (vipCount < maxVip) {
                vip = 0==i%3; // los dividendos de 3 son vip
                if (vip) vipCount++;
            } else {
                vip = false; // Ya se alcanzó el límite de VIPs
            }
            coches.add(new Coche("Coche " + i, vip, estacionamiento));
        }

        // Lanzar los hilos
        for (Coche c : coches) {
            c.start();
        }

        // Esperar a que todos terminen
        for (Coche c : coches) {
            try {
                c.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        int aparcados = estacionamiento.obtenerValor();
        System.out.println("Se han aparcado "+aparcados+" coches de "+totalCoches);
        System.out.println("Se quedaron fuera "+(totalCoches-aparcados));
    }
}
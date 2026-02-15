package ito.poo;

public class app {
    static Mascota mascota;

    static void run() {
        mascota = new Mascota("Satun", 2, "perro", "chihuahua");
        System.out.println(mascota);

        mascota.cumpleanios();
        System.out.println("Después de cumplir años: " + mascota);
    }

    public static void main(String[] args) {
        run();
    }
}

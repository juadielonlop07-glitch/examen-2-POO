package examen2;

public class Main {
    public static void main(String[] args) {

        GestorReservas gestor = new GestorReservas(4);

        Reserva t1 = new salaTradicional("T01", "zootopia", 10.000, 140);
        Reserva t2 = new salaTradicional("T02", "Super Mario", 11.000, 110);

        Reserva d1 = new sala3D("D01", "Avatar 2", 20.000, 4.000);
        Reserva d2 = new sala3D("D02", "Jurassic World", 10.000, 4.000);

        gestor.agregarReserva(t1);
        gestor.agregarReserva(t2);
        gestor.agregarReserva(d1);
        gestor.agregarReserva(d2);

        double total = 0;

        System.out.println("=== LISTADO DE RESERVAS ===");

        for (Reserva r : gestor.getReservas()) {
            if (r != null) {
                System.out.println(r.obtenerDetalles());

                if (r instanceof sala3D) {
                    sala3D s3d = (sala3D) r;
                    total += r.getcostoBase() + s3d.getValorLentes();
                } else {
                    total += r.getcostoBase();
                }
            }
        }

        System.out.println("Costo total: " + total);
    }
}


package examen2;

public class sala3D extends Reserva {    

    private double valorlentes;

     public sala3D(String codigo, String nombrepelicula, double costoBase, double valorlentes){
        super(codigo, nombrepelicula, costoBase);
        this.valorlentes = valorlentes;
     }

public String obtenerDetalles() {
        return super.obtenerDetalles() +
               " - valorlentes: " + valorlentes;
    }

    public double getValorLentes() {
        return valorlentes;
    }
}

    
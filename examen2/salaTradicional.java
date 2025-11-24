package examen2;

public class salaTradicional extends Reserva {    

    private int duracionMin;

     public salaTradicional(String codigo, String nombrepelicula, double costoBase, int duracionMin){
        super(codigo, nombrepelicula, costoBase);
        this.duracionMin = duracionMin;
     }

 public String obtenerDetalles() {
        return super.obtenerDetalles() +
               " - duracion: " + duracionMin;
    }

    public double getduracionMin() {
        return duracionMin;
    }
}
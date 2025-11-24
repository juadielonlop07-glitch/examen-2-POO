package examen2;

public class Reserva {

    private String codigo;
    private String nombrepelicula;
    private double costoBase;

public Reserva(String codigo, String nombrepelicula, double costoBase){

    this.codigo = codigo;
    this.nombrepelicula = nombrepelicula;
    this.costoBase = costoBase;

}
 public String getcodigo() {
        return codigo;
}
 public String getnombrepelicula() {
        return nombrepelicula;
}
public double getcostoBase(){
        return costoBase;
}
public void setNombre(String nombrepelicula){
        this.nombrepelicula = nombrepelicula;
    }
public void setcostoBase(double costoBase){
        this.costoBase = costoBase;
}

public String obtenerDetalles() {
        return "Codigo: " + codigo + " - nombrepelicula: " + nombrepelicula + " - costoBase: " + costoBase;

    
}
}
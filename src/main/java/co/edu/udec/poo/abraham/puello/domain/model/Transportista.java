package co.edu.udec.poo.abraham.puello.domain.model;

public class Transportista {
    private final int id;
    private final String nombre, servicio;
    public Transportista(int id,String nombre,String servicio){this.id=id;this.nombre=nombre;this.servicio=servicio;}
    public int getId(){return id;}
    @Override public String toString(){return "Transportista #"+id+" | "+nombre+" | "+servicio;}
}

package co.edu.udec.poo.abraham.puello.domain.model;

public class Destino {
    private final int id;
    private final String nombre, direccion, tipo;
    public Destino(int id,String nombre,String direccion,String tipo){this.id=id;this.nombre=nombre;this.direccion=direccion;this.tipo=tipo;}
    public int getId(){return id;}
    @Override public String toString(){return "Destino #"+id+" | "+nombre+" | "+tipo+" | "+direccion;}
}

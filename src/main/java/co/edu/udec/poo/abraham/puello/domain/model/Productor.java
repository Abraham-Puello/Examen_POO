package co.edu.udec.poo.abraham.puello.domain.model;

public class Productor {
    private final int id;
    private final String nombre, direccion, actividad;
    public Productor(int id, String nombre, String direccion, String actividad) {
        this.id=id; this.nombre=nombre; this.direccion=direccion; this.actividad=actividad;
    }
    public int getId(){return id;}
    public String getNombre(){return nombre;}
    @Override public String toString(){return "Productor #"+id+" | "+nombre+" | "+direccion+" | "+actividad;}
}

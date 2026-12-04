package co.edu.udec.poo.abraham.puello.domain.model;

public class Envase {
    private final int id;
    private final String tipo, estado;
    public Envase(int id,String tipo,String estado){this.id=id;this.tipo=tipo;this.estado=estado;}
    public int getId(){return id;}
    @Override public String toString(){return "Envase #"+id+" | "+tipo+" | estado: "+estado;}
}

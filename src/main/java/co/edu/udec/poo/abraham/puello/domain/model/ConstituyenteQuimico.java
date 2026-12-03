package co.edu.udec.poo.abraham.puello.domain.model;

public class ConstituyenteQuimico {
    private final int id;
    private final String nombre, unidad;
    public ConstituyenteQuimico(int id,String nombre,String unidad){this.id=id;this.nombre=nombre;this.unidad=unidad;}
    public int getId(){return id;}
    public String getUnidad(){return unidad;}
    @Override public String toString(){return "Constituyente #"+id+" | "+nombre+" ("+unidad+")";}
}

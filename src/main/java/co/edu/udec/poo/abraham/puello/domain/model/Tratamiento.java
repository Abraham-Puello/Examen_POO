package co.edu.udec.poo.abraham.puello.domain.model;

import java.time.LocalDate;
public class Tratamiento {
    private final int id;
    private final Traslado traslado;
    private final String tipo, descripcion;
    private final LocalDate fecha;
    public Tratamiento(int id,Traslado traslado,String tipo,String descripcion,LocalDate fecha){
        if(traslado.getFechaLlegada()==null) throw new IllegalArgumentException("El traslado debe haber llegado.");
        if(fecha.isBefore(traslado.getFechaLlegada())) throw new IllegalArgumentException("El tratamiento no puede ser anterior a la llegada.");
        this.id=id;this.traslado=traslado;this.tipo=tipo;this.descripcion=descripcion;this.fecha=fecha;
    }
    public int getId(){return id;}
    @Override public String toString(){return "Tratamiento #"+id+" | traslado #"+traslado.getId()+" | "+tipo+" | "+descripcion+" | "+fecha;}
}

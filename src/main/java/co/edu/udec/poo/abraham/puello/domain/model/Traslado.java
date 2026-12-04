package co.edu.udec.poo.abraham.puello.domain.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public class Traslado {
    private final int id;
    private final Residuo residuo;
    private final Destino destino;
    private final Envase envase;
    private final double cantidadKg;
    private final LocalDate fechaSalida;
    private final List<ParticipacionTransporte> participaciones=new ArrayList<>();
    private LocalDate fechaLlegada;
    private String estado="EN TRÁNSITO";
    public Traslado(int id,Residuo residuo,Destino destino,double cantidadKg,LocalDate fechaSalida){
        if(cantidadKg<=0) throw new IllegalArgumentException("La cantidad a trasladar debe ser positiva.");
        this.id=id;this.residuo=residuo;this.destino=destino;this.envase=residuo.getEnvase();this.cantidadKg=cantidadKg;this.fechaSalida=fechaSalida;
    }
    public int getId(){return id;}
    public Residuo getResiduo(){return residuo;}
    public double getCantidadKg(){return cantidadKg;}
    public LocalDate getFechaLlegada(){return fechaLlegada;}
    public void agregarParticipacion(ParticipacionTransporte p){
        if(fechaLlegada!=null) throw new IllegalStateException("No se puede modificar un traslado finalizado.");
        participaciones.add(p);
    }
    public void registrarLlegada(LocalDate fecha){
        if(fecha.isBefore(fechaSalida)) throw new IllegalArgumentException("La llegada no puede ser anterior a la salida.");
        if(participaciones.isEmpty()) throw new IllegalStateException("Registra al menos una empresa transportista.");
        fechaLlegada=fecha;estado="ENTREGADO";
    }
    public List<ParticipacionTransporte> getParticipaciones(){return Collections.unmodifiableList(participaciones);}
    public double costoTotal(){return participaciones.stream().mapToDouble(ParticipacionTransporte::getCosto).sum();}
    @Override public String toString(){return "Traslado #"+id+" | residuo: "+residuo.getCodigo()+" (productor #"+residuo.getProductor().getId()+") | "+cantidadKg+" kg | destino: "+destino+" | envase: "+envase+" | salida: "+fechaSalida+" | llegada: "+(fechaLlegada==null?"pendiente":fechaLlegada)+" | "+estado+" | costo: $"+costoTotal();}
}
